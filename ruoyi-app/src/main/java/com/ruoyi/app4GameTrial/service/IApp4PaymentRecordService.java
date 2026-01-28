package com.ruoyi.app4GameTrial.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.po.app.alipay.AlipayFundTransUniTransferReturnPo;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app4GameTrial.domain.App4PaymentRecord;
import com.ruoyi.app4GameTrial.domain.App4User;
import com.ruoyi.app4GameTrial.domain.App4UserBalanceLog;

import java.util.List;

/**
 * 打款记录Service接口
 *
 * @author ruoyi
 * @date 2025-12-14
 */
public interface IApp4PaymentRecordService extends IService<App4PaymentRecord> {
    /**
     * 查询打款记录
     *
     * @param id 打款记录主键
     * @return 打款记录
     */
    public App4PaymentRecord selectApp4PaymentRecordById(Long id);

    /**
     * 查询打款记录列表
     *
     * @param app4PaymentRecord 打款记录
     * @return 打款记录集合
     */
    public List<App4PaymentRecord> selectApp4PaymentRecordList(App4PaymentRecord app4PaymentRecord);

    /**
     * 新增打款记录
     *
     * @param app4PaymentRecord 打款记录
     * @return 结果
     */
    public boolean insertApp4PaymentRecord(App4PaymentRecord app4PaymentRecord);

    /**
     * 修改打款记录
     *
     * @param app4PaymentRecord 打款记录
     * @return 结果
     */
    public boolean updateApp4PaymentRecord(App4PaymentRecord app4PaymentRecord);

    /**
     * 根据id获取数据
     *
     * @param id 打款记录主键
     * @return 打款记录
     */
    public App4PaymentRecord getMesById(Long id);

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
     * 用户余额变更记录表进行与记录转账记录(默认使用app_config表配置里的默认支付小程序)
     *
     * @param log       用户余额变更记录
     * @param appUser   用户表信息
     * @return 打款结果
     */
    AlipayFundTransUniTransferReturnPo transferFundsByUserBalanceLog(App4UserBalanceLog log, App4User appUser);

    /**
     * 支付宝转账失败，记录失败原因
     *
     * @param log      用户余额变更记录
     * @param returnPo
     */
    void saveErrLog(App4UserBalanceLog log, AlipayFundTransUniTransferReturnPo returnPo);
}
