package com.ruoyi.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.domain.AppApplet;
import com.ruoyi.app.domain.AppPaymentRecord;
import com.ruoyi.app.domain.AppUser;
import com.ruoyi.app.domain.AppUserBalanceLog;
import com.ruoyi.app.domain.AppUserRealName;
import com.ruoyi.app.mapper.AppPaymentRecordMapper;
import com.ruoyi.app.po.app.alipay.AlipayFundTransUniTransferReturnPo;
import com.ruoyi.app.service.IAliPayService;
import com.ruoyi.app.service.IAppAppletService;
import com.ruoyi.app.service.IAppPaymentRecordService;
import com.ruoyi.app.service.IAppUserBalanceLogService;
import com.ruoyi.app.service.IAppUserRealNameService;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.utils.bean.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

/**
 * 打款记录Service业务层处理
 *
 * @author ruoyi
 * @date 2025-09-30
 */
@Service
public class AppPaymentRecordServiceImpl extends ServiceImpl<AppPaymentRecordMapper, AppPaymentRecord> implements IAppPaymentRecordService {


    @Autowired
    private IAppUserBalanceLogService appUserBalanceLogService;
    @Autowired
    private IAppUserRealNameService appUserRealNameService;
    @Autowired
    private IAliPayService aliPayService;
    @Autowired
    private IAppAppletService appAppletService;

    /**
     * 查询打款记录
     *
     * @param id 打款记录主键
     * @return 打款记录
     */
    @Override
    public AppPaymentRecord selectAppPaymentRecordById(Long id) {
        return this.getMesById(id);
    }

    /**
     * 查询打款记录列表
     *
     * @param appPaymentRecord 打款记录
     * @return 打款记录
     */
    @Override
    public List<AppPaymentRecord> selectAppPaymentRecordList(AppPaymentRecord appPaymentRecord) {
        return this.getBaseMapper().selectAppPaymentRecordList(appPaymentRecord);
    }

    /**
     * 新增打款记录
     *
     * @param appPaymentRecord 打款记录
     * @return 结果
     */
    @Override
    public boolean insertAppPaymentRecord(AppPaymentRecord appPaymentRecord) {
        return this.save(appPaymentRecord);
    }

    /**
     * 修改打款记录
     *
     * @param appPaymentRecord 打款记录
     * @return 结果
     */
    @Override
    public boolean updateAppPaymentRecord(AppPaymentRecord appPaymentRecord) {
        return this.updateById(appPaymentRecord);
    }

    /**
     * 根据id获取数据
     *
     * @param id 打款记录主键
     * @return 打款记录
     */
    @Override
    public AppPaymentRecord getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        AppPaymentRecord byId = this.getById(id);
        if (ObjectUtils.isEmpty(byId)) {
            throw new RuntimeException("未找到对应数据");
        }
        return byId;
    }

    @Override
    public boolean deleteByIds(Long[] ids) {
        return this.removeBatchByIds(Arrays.asList(ids));
    }

    @Override
    public boolean updateStatus(UpdateStatusVio vio) {
        LambdaUpdateWrapper<AppPaymentRecord> lamU = new LambdaUpdateWrapper<>();
        lamU.eq(AppPaymentRecord::getId, vio.getId());
        lamU.set(AppPaymentRecord::getStatus, vio.getStatus());
        lamU.setSql("version=version+1");
        return this.update(lamU);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AlipayFundTransUniTransferReturnPo transferFundsByUserBalanceLog(AppUserBalanceLog log, AppUser appUser, AppApplet appApplet) {
        if (!AppConst.USER_BALANCE_LOG_STATUS_0.equals(log.getStatus())) {
            // 非待打款状态
            return new AlipayFundTransUniTransferReturnPo("非打款状态");
        }
        // 修改用户余额变更记录状态为打款
        log.setStatus(AppConst.USER_BALANCE_LOG_STATUS_1);
        this.appUserBalanceLogService.updateById(log);
        // 保存打款记录
        BigDecimal balanceChange = log.getBalanceChange();
        BigDecimal amount = balanceChange.negate();
        // 保存打款记录
        String userTbId = log.getUserTbId();
        if (StringUtils.isEmpty(userTbId) || ObjectUtils.isEmpty(amount)) {
            throw new RuntimeException("参数不完整");
        }
        AppPaymentRecord record = new AppPaymentRecord();
        BeanUtils.copyProperties(log, record);
        record.setRelBalanceLog(log.getId());
        record.setStatus(AppConst.STATUS_TRUE);
        record.setAmount(amount);
        if (ObjectUtils.isEmpty(appApplet)) {
            appApplet = this.appAppletService.getByAppIdNotNull(appUser.getAppId());
        }
        if (AppConst.APPLET_MODEL_TYPE_2.equals(appApplet.getModelType())) {
            // 财神
            // 实名
            AppUserRealName appUserRealName = this.appUserRealNameService.getRealNameByUserTbId(userTbId);
            if (ObjectUtils.isEmpty(appUserRealName)) {
                throw new RuntimeException("请先完成实名认证");
            }
            record.setIdentityType("ALIPAY_LOGON_ID");
            record.setIdentity(appUserRealName.getAlipayLogonId());
            record.setRealName(appUserRealName.getAlipayName());
        } else {
            switch (appUser.getLoginType()) {
                case AppConst.APP_USER_LOGIN_TYPE_1:
                    // openid使用支付宝账号打款
                    record.setIdentityType("ALIPAY_LOGON_ID");
                    record.setIdentity(appUser.getAlipayLogonId());
                    record.setRealName(appUser.getRealName());
                    break;
                case AppConst.APP_USER_LOGIN_TYPE_2:
                    record.setIdentity(appUser.getUserId());
                    record.setIdentityType("ALIPAY_USER_ID");
                    break;
                default:
                    throw new RuntimeException("用户登录方式有误：" + appUser.getLoginType());
            }
        }
        if (!this.save(record)) {
            throw new RuntimeException("保存打款记录失败");
        }
        // 真实打款
        AlipayFundTransUniTransferReturnPo returnPo = this.aliPayService.alipayFundTransUniTransfer(record, appApplet.getDesignatedPayment());
        if (returnPo.isSuccess()) {
            BeanUtils.copyProperties(returnPo, record);
            this.updateById(record);
        }
        return returnPo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AlipayFundTransUniTransferReturnPo transferFundsByUserBalanceLog(AppUserBalanceLog log, AppUser appUser) {
        return transferFundsByUserBalanceLog(log, appUser, null);
    }

    @Override
    public void saveErrLog(AppUserBalanceLog log, AlipayFundTransUniTransferReturnPo returnPo) {
        AppPaymentRecord record = new AppPaymentRecord();
        BeanUtils.copyProperties(returnPo, record);
        record.setStatus(AppConst.STATUS_FALSE);
        record.setUserTbId(log.getUserTbId());
        // 打款金额为记录变更表的变更金额 * -1
        record.setAmount(log.getBalanceChange().negate());
        this.save(record);
    }

    @Override
    public boolean updateSecondaryVerificationLabel(UpdateStatusVio vio) {
        LambdaUpdateWrapper<AppPaymentRecord> lamU = Wrappers.lambdaUpdate();
        lamU.eq(AppPaymentRecord::getId, vio.getId());
        lamU.set(AppPaymentRecord::getSecondaryVerificationLabel, vio.getStatus());
        return this.update(lamU);
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<AppPaymentRecord> getLamQ() {
        LambdaQueryWrapper<AppPaymentRecord> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(AppPaymentRecord::getCreateTime);
        return lamQ;
    }

}
