package com.ruoyi.app4GameTrial.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.po.app.userBalanceLog.UserBalanceLogReviewPo;
import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.app.vio.PageParamVio;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app.vio.app.userBalanceLog.UserBalanceLogReviewPassVio;
import com.ruoyi.app.vio.userBalanceLog.UserBalanceLogListVio;
import com.ruoyi.app4GameTrial.domain.App4GameTrialCallBack;
import com.ruoyi.app4GameTrial.domain.App4UserBalanceLog;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 用户余额变更Service接口
 *
 * @author ruoyi
 * @date 2025-11-24
 */
public interface IApp4UserBalanceLogService extends IService<App4UserBalanceLog> {
    /**
     * 查询用户余额变更
     *
     * @param id 用户余额变更主键
     * @return 用户余额变更
     */
    public App4UserBalanceLog selectApp4UserBalanceLogById(Long id);

    /**
     * 查询用户余额变更列表
     *
     * @param app4UserBalanceLog 用户余额变更
     * @return 用户余额变更集合
     */
    public List<App4UserBalanceLog> selectApp4UserBalanceLogList(App4UserBalanceLog app4UserBalanceLog);

    /**
     * 新增用户余额变更
     *
     * @param app4UserBalanceLog 用户余额变更
     * @return 结果
     */
    public boolean insertApp4UserBalanceLog(App4UserBalanceLog app4UserBalanceLog);

    /**
     * 修改用户余额变更
     *
     * @param app4UserBalanceLog 用户余额变更
     * @return 结果
     */
    public boolean updateApp4UserBalanceLog(App4UserBalanceLog app4UserBalanceLog);

    /**
     * 根据id获取数据
     *
     * @param id 用户余额变更主键
     * @return 用户余额变更
     */
    public App4UserBalanceLog getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的用户余额变更主键集合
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
     * 审核通过
     *
     * @param vio 审核信息
     * @return 结果
     */
    UserBalanceLogReviewPo reviewPass(GetByIdVio vio);

    /**
     * 审核拒绝
     *
     * @param vio 审核信息
     * @return 结果
     */
    boolean reviewReject(UserBalanceLogReviewPassVio vio);

    /**
     * 获取余额变更状态信息
     *
     * @return 余额变更状态信息
     */
    LabelValueMapListPo getUserBalanceLogStatusMes();

    /**
     * 删除所有记录
     *
     * @return 结果
     */
    boolean deleteAll(UserBalanceLogListVio vio);

    /**
     * 获取用户累计提现余额
     *
     * @param userTbId 用户表id
     * @return 累计提现余额
     */
    BigDecimal getAccumulatedWithdrawalByUserTbId(String userTbId);

    /**
     * 批量获取用户累计提现余额
     *
     * @param userTbIdList 查询的用户表id
     * @return 用户id: 累计提现余额(为空的填充0)
     */
    Map<String, BigDecimal> getAccumulatedWithdrawalMapByUserTbId(List<String> userTbIdList);

    /**
     * 用户查看余额明细
     *
     * @param vio 查询条件
     * @return 分页数据
     */
    IPage<App4UserBalanceLog> pageSelect(PageParamVio vio);

    /**
     * 闲玩任务回调修改用户余额,并返回最新余额
     *
     * @param callBack 回调内容
     * @return 修改后余额
     */
    void addBalanceByApp4GameTrialCallBack(App4GameTrialCallBack callBack);

    /**
     * 获取用户余额完成任务数
     *
     * @param userTbId 用户表id
     * @return 完成的任务数
     */
    Long countTaskSuccessByUserId(String userTbId);
}
