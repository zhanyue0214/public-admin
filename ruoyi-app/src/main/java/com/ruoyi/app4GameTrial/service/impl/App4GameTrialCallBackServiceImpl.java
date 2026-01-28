package com.ruoyi.app4GameTrial.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app4GameTrial.domain.App4GameTrialCallBack;
import com.ruoyi.app4GameTrial.mapper.App4GameTrialCallBackMapper;
import com.ruoyi.app4GameTrial.po.callBack.XianWanCallBackMesPo;
import com.ruoyi.app4GameTrial.po.callBack.XianWanCallBackPo;
import com.ruoyi.app4GameTrial.po.config.App4GameTrialConfigPo;
import com.ruoyi.app4GameTrial.service.IApp4GameTrialCallBackService;
import com.ruoyi.app4GameTrial.service.IApp4GameTrialConfigService;
import com.ruoyi.app4GameTrial.service.IApp4UserBalanceLogService;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.common.utils.sign.Md5Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * 闲玩回调Service业务层处理
 *
 * @author ruoyi
 * @date 2025-12-12
 */
@Service
public class App4GameTrialCallBackServiceImpl extends ServiceImpl<App4GameTrialCallBackMapper, App4GameTrialCallBack> implements IApp4GameTrialCallBackService {

    @Autowired
    private IApp4GameTrialConfigService app4GameTrialConfigService;
    @Autowired
    private IApp4UserBalanceLogService app4UserBalanceLogService;

    /**
     * 查询闲玩回调
     *
     * @param id 闲玩回调主键
     * @return 闲玩回调
     */
    @Override
    public App4GameTrialCallBack selectApp4GameTrialCallBackById(Long id) {
        return this.getMesById(id);
    }

    /**
     * 查询闲玩回调列表
     *
     * @param app4GameTrialCallBack 闲玩回调
     * @return 闲玩回调
     */
    @Override
    public List<App4GameTrialCallBack> selectApp4GameTrialCallBackList(App4GameTrialCallBack app4GameTrialCallBack) {
        return this.getBaseMapper().selectApp4GameTrialCallBackList(app4GameTrialCallBack);
    }

    /**
     * 新增闲玩回调
     *
     * @param app4GameTrialCallBack 闲玩回调
     * @return 结果
     */
    @Override
    public boolean insertApp4GameTrialCallBack(App4GameTrialCallBack app4GameTrialCallBack) {
        return this.save(app4GameTrialCallBack);
    }

    /**
     * 修改闲玩回调
     *
     * @param app4GameTrialCallBack 闲玩回调
     * @return 结果
     */
    @Override
    public boolean updateApp4GameTrialCallBack(App4GameTrialCallBack app4GameTrialCallBack) {
        return this.updateById(app4GameTrialCallBack);
    }

    /**
     * 根据id获取数据
     *
     * @param id 闲玩回调主键
     * @return 闲玩回调
     */
    @Override
    public App4GameTrialCallBack getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        App4GameTrialCallBack byId = this.getById(id);
        if (ObjectUtils.isEmpty(byId)) {
            throw new RuntimeException("未找到对应数据");
        }
        return byId;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteByIds(Long[] ids) {
        return this.removeBatchByIds(Arrays.asList(ids));
    }

    @Override
    public boolean updateStatus(UpdateStatusVio vio) {
        LambdaUpdateWrapper<App4GameTrialCallBack> lamU = new LambdaUpdateWrapper<>();
        lamU.eq(App4GameTrialCallBack::getId, vio.getId());
        lamU.set(App4GameTrialCallBack::getStatus, vio.getStatus());
        lamU.setSql("version=version+1");
        return this.update(lamU);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public XianWanCallBackPo callBack(Map<String, Object> params) {
        // 获取回调内容
        JSONObject jsonObject = JSONObject.parseObject(JSONObject.toJSONString(params));
        // 校验回调内容
        XianWanCallBackMesPo mesPo = jsonObject.to(XianWanCallBackMesPo.class);
        this.checkCallBack(mesPo);
        // 保存回调内容
        App4GameTrialCallBack callBack = new App4GameTrialCallBack();
        BeanUtils.copyProperties(mesPo, callBack);
        callBack.setMes(jsonObject.toJSONString());
        try {
            App4GameTrialConfigPo configPo = this.app4GameTrialConfigService.getByRedis();
            String appid = callBack.getAppid();
            String key;
            if (appid.equals(configPo.getAndroidAppid())) {
                key = configPo.getAndroidServiceKey();
            } else if (appid.equals(configPo.getIosAppid())) {
                key = configPo.getIosServiceKey();
            } else {
                throw new RuntimeException("appId有误");
            }
            StringBuilder sb = new StringBuilder();
            // 校验keycode
            // adid+appid+ordernum+dlevel+deviceid +appsign+price+money+key , 并转大写
            String md5Mes = Md5Utils.hash(sb.append(mesPo.getAdid()).append(mesPo.getAppid()).append(mesPo.getOrdernum())
                    .append(mesPo.getDlevel()).append(mesPo.getDeviceid()).append(mesPo.getAppsign())
                    .append(mesPo.getPrice()).append(mesPo.getMoney()).append(key).toString()).toUpperCase();
            if (!md5Mes.equals(mesPo.getKeycode())) {
                throw new RuntimeException("keycode有误");
            }
            // 实际金额为闲玩返回的金额
            callBack.setCommission(new BigDecimal(callBack.getMoney()));
            // 校验完成，修改用户余额
            this.app4UserBalanceLogService.addBalanceByApp4GameTrialCallBack(callBack);
            callBack.setStatus(AppConst.SUCCESS_OR_ERR_STATUS_1);
        } catch (Exception e) {
            callBack.setErrMes(e.getMessage());
            callBack.setStatus(AppConst.SUCCESS_OR_ERR_STATUS_2);
        }
        XianWanCallBackPo po = new XianWanCallBackPo();
        po.setSuccess(1);
        po.setMessage("接收成功");
        return po;
    }

    @Override
    public void checkCallBack(XianWanCallBackMesPo mesPo) {
        if (ObjectUtils.isEmpty(mesPo)) {
            throw new RuntimeException("参数有误");
        }
        App4GameTrialCallBack byOrderNum = this.getByOrderNumAndStatusIsSuccess(mesPo.getOrdernum());
        if (!ObjectUtils.isEmpty(byOrderNum)) {
            throw new RuntimeException("该订单已做过处理");
        }
    }

    @Override
    public App4GameTrialCallBack getByOrderNumAndStatusIsSuccess(String orderNum) {
        if (ObjectUtils.isEmpty(orderNum)) {
            throw new RuntimeException("订单号不能为空");
        }
        LambdaQueryWrapper<App4GameTrialCallBack> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(App4GameTrialCallBack::getOrdernum, orderNum);
        lamQ.eq(App4GameTrialCallBack::getStatus, AppConst.SUCCESS_OR_ERR_STATUS_1);
        List<App4GameTrialCallBack> list = this.list(lamQ);
        if (CollectionUtils.isEmpty(list)) {
            return null;
        }
        return list.get(0);
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<App4GameTrialCallBack> getLamQ() {
        LambdaQueryWrapper<App4GameTrialCallBack> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(App4GameTrialCallBack::getCreateTime);
        return lamQ;
    }

}
