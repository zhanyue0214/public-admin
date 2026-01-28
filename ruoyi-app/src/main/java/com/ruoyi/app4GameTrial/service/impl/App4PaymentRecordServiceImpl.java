package com.ruoyi.app4GameTrial.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.domain.AppApplet;
import com.ruoyi.app.po.app.alipay.AlipayFundTransUniTransferReturnPo;
import com.ruoyi.app.service.IAliPayService;
import com.ruoyi.app.service.IAppAppletService;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app4GameTrial.domain.App4PaymentRecord;
import com.ruoyi.app4GameTrial.domain.App4User;
import com.ruoyi.app4GameTrial.domain.App4UserBalanceLog;
import com.ruoyi.app4GameTrial.domain.App4UserRealName;
import com.ruoyi.app4GameTrial.mapper.App4PaymentRecordMapper;
import com.ruoyi.app4GameTrial.service.IApp4PaymentRecordService;
import com.ruoyi.app4GameTrial.service.IApp4UserBalanceLogService;
import com.ruoyi.app4GameTrial.service.IApp4UserRealNameService;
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
 * @date 2025-12-14
 */
@Service
public class App4PaymentRecordServiceImpl extends ServiceImpl<App4PaymentRecordMapper, App4PaymentRecord> implements IApp4PaymentRecordService {

    @Autowired
    private IApp4UserBalanceLogService app4UserBalanceLogService;
    @Autowired
    private IApp4UserRealNameService app4UserRealNameService;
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
    public App4PaymentRecord selectApp4PaymentRecordById(Long id) {
        return this.getMesById(id);
    }

    /**
     * 查询打款记录列表
     *
     * @param app4PaymentRecord 打款记录
     * @return 打款记录
     */
    @Override
    public List<App4PaymentRecord> selectApp4PaymentRecordList(App4PaymentRecord app4PaymentRecord) {
        return this.getBaseMapper().selectApp4PaymentRecordList(app4PaymentRecord);
    }

    /**
     * 新增打款记录
     *
     * @param app4PaymentRecord 打款记录
     * @return 结果
     */
    @Override
    public boolean insertApp4PaymentRecord(App4PaymentRecord app4PaymentRecord) {
        return this.save(app4PaymentRecord);
    }

    /**
     * 修改打款记录
     *
     * @param app4PaymentRecord 打款记录
     * @return 结果
     */
    @Override
    public boolean updateApp4PaymentRecord(App4PaymentRecord app4PaymentRecord) {
        return this.updateById(app4PaymentRecord);
    }

    /**
     * 根据id获取数据
     *
     * @param id 打款记录主键
     * @return 打款记录
     */
    @Override
    public App4PaymentRecord getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        App4PaymentRecord byId = this.getById(id);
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
        LambdaUpdateWrapper<App4PaymentRecord> lamU = new LambdaUpdateWrapper<>();
        lamU.eq(App4PaymentRecord::getId, vio.getId());
        lamU.set(App4PaymentRecord::getStatus, vio.getStatus());
        lamU.setSql("version=version+1");
        return this.update(lamU);
    }

    @Override
    public AlipayFundTransUniTransferReturnPo transferFundsByUserBalanceLog(App4UserBalanceLog log, App4User appUser) {
        if (!AppConst.USER_BALANCE_LOG_STATUS_0.equals(log.getStatus())) {
            // 非待打款状态
            return new AlipayFundTransUniTransferReturnPo("非打款状态");
        }
        // 获取默认打款小程序
        AppApplet appApplet = this.appAppletService.getByConfigDefaultPayment();
        // 修改用户余额变更记录状态为打款
        log.setStatus(AppConst.USER_BALANCE_LOG_STATUS_1);
        this.app4UserBalanceLogService.updateById(log);
        // 保存打款记录
        BigDecimal balanceChange = log.getBalanceChange();
        BigDecimal amount = balanceChange.negate();
        // 保存打款记录
        String userTbId = log.getUserTbId();
        if (StringUtils.isEmpty(userTbId) || ObjectUtils.isEmpty(amount)) {
            throw new RuntimeException("参数不完整");
        }
        App4PaymentRecord record = new App4PaymentRecord();
        BeanUtils.copyProperties(log, record);
        record.setRelBalanceLog(log.getId());
        record.setStatus(AppConst.STATUS_TRUE);
        record.setAmount(amount);
        // 财神
        // 实名
        App4UserRealName appUserRealName = this.app4UserRealNameService.getRealNameByUserTbId(userTbId);
        if (ObjectUtils.isEmpty(appUserRealName)) {
            throw new RuntimeException("请先完成实名认证");
        }
        record.setIdentityType("ALIPAY_LOGON_ID");
        record.setIdentity(appUserRealName.getAlipayLogonId());
        record.setRealName(appUserRealName.getAlipayName());
        record.setAlipayFundTransUniTransferOrderTitle("游戏秒赚奖励");
        record.setAlipayFundTransUniTransferRemark(null);
        if (!this.save(record)) {
            throw new RuntimeException("保存打款记录失败");
        }
        // 真实打款
        Long paymentAppletId = null;
        if (!ObjectUtils.isEmpty(appApplet.getDesignatedPayment())) {
            paymentAppletId = appApplet.getDesignatedPayment();
        } else {
            paymentAppletId = appApplet.getId();
        }
        AlipayFundTransUniTransferReturnPo returnPo = this.aliPayService.alipayFundTransUniTransfer(record, paymentAppletId);
        if (returnPo.isSuccess()) {
            BeanUtils.copyProperties(returnPo, record);
            this.updateById(record);
        }
        return returnPo;
    }

    @Override
    public void saveErrLog(App4UserBalanceLog log, AlipayFundTransUniTransferReturnPo returnPo) {
        App4PaymentRecord record = new App4PaymentRecord();
        BeanUtils.copyProperties(returnPo, record);
        record.setStatus(AppConst.STATUS_FALSE);
        record.setUserTbId(log.getUserTbId());
        // 打款金额为记录变更表的变更金额 * -1
        record.setAmount(log.getBalanceChange().negate());
        this.save(record);
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<App4PaymentRecord> getLamQ() {
        LambdaQueryWrapper<App4PaymentRecord> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(App4PaymentRecord::getCreateTime);
        return lamQ;
    }

}
