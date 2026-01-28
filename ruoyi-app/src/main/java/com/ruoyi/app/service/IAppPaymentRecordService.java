package com.ruoyi.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.domain.AppApplet;
import com.ruoyi.app.domain.AppPaymentRecord;
import com.ruoyi.app.domain.AppUser;
import com.ruoyi.app.domain.AppUserBalanceLog;
import com.ruoyi.app.po.app.alipay.AlipayFundTransUniTransferReturnPo;
import com.ruoyi.app.vio.UpdateStatusVio;

import java.util.List;

/**
 * 打款记录Service接口
 *
 * @author ruoyi
 * @date 2025-09-30
 */
public interface IAppPaymentRecordService extends IService<AppPaymentRecord> {
    /**
     * 查询打款记录
     *
     * @param id 打款记录主键
     * @return 打款记录
     */
    public AppPaymentRecord selectAppPaymentRecordById(Long id);

    /**
     * 查询打款记录列表
     *
     * @param appPaymentRecord 打款记录
     * @return 打款记录集合
     */
    public List<AppPaymentRecord> selectAppPaymentRecordList(AppPaymentRecord appPaymentRecord);

    /**
     * 新增打款记录
     *
     * @param appPaymentRecord 打款记录
     * @return 结果
     */
    public boolean insertAppPaymentRecord(AppPaymentRecord appPaymentRecord);

    /**
     * 修改打款记录
     *
     * @param appPaymentRecord 打款记录
     * @return 结果
     */
    public boolean updateAppPaymentRecord(AppPaymentRecord appPaymentRecord);

    /**
     * 根据id获取数据
     *
     * @param id 打款记录主键
     * @return 打款记录
     */
    public AppPaymentRecord getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的打款记录主键集合
     * @return 结果
     */
    public boolean deleteByIds(Long[] ids);

    /**
     * 修改状态
     *
     * @param vio 修改内容
     * @return 结果
     */
    boolean updateStatus(UpdateStatusVio vio);

    /**
     * 用户余额变更记录表进行与记录转账记录
     *
     * @param log       用户余额变更记录
     * @param appUser   用户表信息
     * @param appApplet 当前小程序（传空则方法内根据用户表获取）
     * @return 打款结果
     */
    AlipayFundTransUniTransferReturnPo transferFundsByUserBalanceLog(AppUserBalanceLog log, AppUser appUser, AppApplet appApplet);

    AlipayFundTransUniTransferReturnPo transferFundsByUserBalanceLog(AppUserBalanceLog log, AppUser appUser);

    /**
     * 支付宝转账失败，记录失败原因
     *
     * @param log      用户余额变更记录
     * @param returnPo
     */
    void saveErrLog(AppUserBalanceLog log, AlipayFundTransUniTransferReturnPo returnPo);

    /**
     * 修改二次效验状态
     *
     * @param vio 修改条件
     * @return 结果
     */
    boolean updateSecondaryVerificationLabel(UpdateStatusVio vio);

}
