package com.ruoyi.app.service.impl;

import com.alipay.api.AlipayApiException;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.domain.AlipayDataDataserviceXlightTaskQueryModel;
import com.alipay.api.request.AlipayDataDataserviceXlightTaskQueryRequest;
import com.alipay.api.response.AlipayDataDataserviceXlightTaskQueryResponse;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.ruoyi.app.domain.AppApplet;
import com.ruoyi.app.domain.AppUserBalanceLog;
import com.ruoyi.app.po.app.task.TaskCheckReturnPo;
import com.ruoyi.app.po.app.user.UserGetBalancePo;
import com.ruoyi.app.service.IAliPayService;
import com.ruoyi.app.service.IAppAppletService;
import com.ruoyi.app.service.IAppTaskRewardConfigService;
import com.ruoyi.app.service.IAppUserBalanceLogService;
import com.ruoyi.app.service.IAppUserService;
import com.ruoyi.app.service.ITaskService;
import com.ruoyi.app.vio.app.task.CheckAdTaskVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.app.util.UserUtil;
import com.ruoyi.common.core.domain.model.app.AppUserLoginPo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * 业务层处理
 *
 * @author cjx
 * @date 2024-04-18
 */
@Service
class TaskServiceImpl implements ITaskService {

    @Autowired
    private IAliPayService aliPayService;
    @Autowired
    private IAppAppletService appAppletService;
    @Autowired
    private IAppUserService appUserService;
    @Autowired
    private IAppTaskRewardConfigService appTaskRewardConfigService;
    @Autowired
    private IAppUserBalanceLogService appUserBalanceLogService;

    @Override
    public TaskCheckReturnPo checkAdTask(CheckAdTaskVio vio) {
        // 获取用户信息
        AppUserLoginPo appUser = UserUtil.appGetLoginUser().getAppUser();
        // 校验任务是否有记录
        AppUserBalanceLog log = this.appUserBalanceLogService.checkByTaskIdAndUserId(vio.getBizId(), appUser.getId());
        TaskCheckReturnPo po = new TaskCheckReturnPo();
        if (!ObjectUtils.isEmpty(log)) {
            // 已有记录
            UserGetBalancePo balance = this.appUserService.getBalance();
            po.setIsFinish(AppConst.STATUS_TRUE_B);
            po.setBalanceAdd(log.getBalanceChange());
            po.setBalanceNow(balance.getBalance());
            po.setResMes("任务已完成");
            return po;
        }
        AppApplet appApplet = this.appAppletService.getByAppIdAndCheckStatus(appUser.getAppId());
        DefaultAlipayClient alipayClient = this.aliPayService.getDefaultAlipayClient(appApplet);
        // 构造请求参数以调用接口
        AlipayDataDataserviceXlightTaskQueryRequest request = new AlipayDataDataserviceXlightTaskQueryRequest();
        AlipayDataDataserviceXlightTaskQueryModel model = new AlipayDataDataserviceXlightTaskQueryModel();
        switch (appUser.getLoginType()) {
            case AppConst.APP_USER_LOGIN_TYPE_1:
                // 设置支付宝用户在应用维度下的唯一id
                model.setOpenId(appUser.getOpenid());
                break;
            case AppConst.APP_USER_LOGIN_TYPE_2:
                // uid参数未来计划废弃，存量商户可继续使用，新商户请使用openid。请根据应用-开发配置-openid配置选择支持的字段。
                model.setUserId(appUser.getUserId());
                break;
            default:
                throw new RuntimeException("登录方式有误");
        }
        // 设置任务流水号
        model.setBizId(vio.getBizId());
        request.setBizModel(model);
        // 第三方代调用模式下请设置app_auth_token
        // request.putOtherTextParam("app_auth_token", "<-- 请填写应用授权令牌 -->");
        try {
            AlipayDataDataserviceXlightTaskQueryResponse response = alipayClient.execute(request);
            if (!"10000".equals(response.getCode())) {
                // 失败
                po.setIsFinish(AppConst.STATUS_FALSE_B);
                po.setResMes(response.getSubMsg());
            } else {
                // 成功
                // 获取配置奖励金额
                BigDecimal addAmount = this.appTaskRewardConfigService.getCommissionByType(AppConst.UPDATE_USER_AMOUNT_TYPE_5);
                // 修改用户余额
                BigDecimal newBalance = this.appUserService.addBalanceWhenTask(appUser.getId(), addAmount, AppConst.UPDATE_USER_AMOUNT_TYPE_5, vio.getBizId(), vio.getIsGameTask());
                po.setIsFinish(AppConst.STATUS_TRUE_B);
                po.setBalanceAdd(addAmount);
                po.setBalanceNow(newBalance);
                po.setResMes("任务已完成");
            }
        } catch (AlipayApiException e) {
            po.setIsFinish(AppConst.STATUS_FALSE_B);
            po.setResMes(e.getMessage());
        }
        return po;
    }
}
