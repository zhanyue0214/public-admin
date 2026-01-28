package com.ruoyi.app.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.domain.AppUserBalanceLog;
import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.po.app.userBalanceLog.UserBalanceLogListPo;
import com.ruoyi.app.po.app.userBalanceLog.UserBalanceLogReviewPo;
import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.app.vio.PageParamVio;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app.vio.app.userBalanceLog.UserBalanceLogBlockVio;
import com.ruoyi.app.vio.app.userBalanceLog.UserBalanceLogReviewPassVio;
import com.ruoyi.app.vio.userBalanceLog.UserBalanceLogListVio;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 用户余额变更Service接口
 *
 * @author ruoyi
 * @date 2025-09-28
 */
public interface IAppUserBalanceLogService extends IService<AppUserBalanceLog> {
    /**
     * 查询用户余额变更
     *
     * @param id 用户余额变更主键
     * @return 用户余额变更
     */
    public AppUserBalanceLog selectAppUserBalanceLogById(Long id);

    /**
     * 查询用户余额变更列表
     *
     * @param vio 用户余额变更
     * @return 用户余额变更集合
     */
    public List<UserBalanceLogListPo> selectAppUserBalanceLogList(UserBalanceLogListVio vio);

    /**
     * 新增用户余额变更
     *
     * @param appUserBalanceLog 用户余额变更
     * @return 结果
     */
    public boolean insertAppUserBalanceLog(AppUserBalanceLog appUserBalanceLog);

    /**
     * 修改用户余额变更
     *
     * @param appUserBalanceLog 用户余额变更
     * @return 结果
     */
    public boolean updateAppUserBalanceLog(AppUserBalanceLog appUserBalanceLog);

    /**
     * 根据id获取数据
     *
     * @param id 用户余额变更主键
     * @return 用户余额变更
     */
    public AppUserBalanceLog getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的用户余额变更主键集合
     * @return 结果
     */
    public boolean deleteByIds(Long[] ids);

    /**
     * 删除所有记录
     *
     * @return 结果
     */
    boolean deleteAll(UserBalanceLogListVio vio);


    /**
     * 检查用户当天是否已经提现，已有提现记录的话抛出异常
     *
     * @param userTbId          用户表ID
     * @param withdrawalRulesId 提现规则表id
     */
    void checkUserWithdrawalToday(String userTbId, Long withdrawalRulesId);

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
     * 用户查看余额明细
     *
     * @param vio 查询条件
     * @return 分页数据
     */
    IPage<AppUserBalanceLog> pageSelect(PageParamVio vio);

    /**
     * 获取余额变更状态信息
     *
     * @return 余额变更状态信息
     */
    LabelValueMapListPo getUserBalanceLogStatusMes();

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
     * 根据任务id和用户id查询
     *
     * @param taskId 任务id
     * @param userId 用户表id
     */
    AppUserBalanceLog checkByTaskIdAndUserId(String taskId, String userId);

    /**
     * 用户查看今日完成游戏任务数
     *
     * @return 今日完成游戏任务数
     */
    Long getTodayCompleteGameTasks();

    /**
     * 查询指定用户的今日完成游戏任务数
     *
     * @param userTbId 用户表id
     * @return 今日完成游戏任务数
     */
    Long getTodayCompleteGameTasks(String userTbId);

    /**
     * 修改二次效验状态
     *
     * @param vio 修改条件
     * @return 结果
     */
    boolean updateSecondaryVerificationLabel(UpdateStatusVio vio);

    /**
     * 用户拉黑
     *
     * @param vio 用户表id
     * @return 结果
     */
    boolean block(UserBalanceLogBlockVio vio);
}
