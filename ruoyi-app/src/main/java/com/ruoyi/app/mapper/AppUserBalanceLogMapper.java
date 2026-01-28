package com.ruoyi.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.app.domain.AppUserBalanceLog;
import com.ruoyi.app.po.app.userBalanceLog.UserBalanceLogGetSumBalanceChangePo;
import com.ruoyi.app.po.app.userBalanceLog.UserBalanceLogGetSumBalanceChangeReturnPo;
import com.ruoyi.app.po.app.userBalanceLog.UserBalanceLogListPo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户余额变更Mapper接口
 *
 * @author ruoyi
 * @date 2025-09-28
 */
public interface AppUserBalanceLogMapper extends BaseMapper<AppUserBalanceLog> {

    /**
     * 查询用户余额变更列表
     *
     * @param appUserBalanceLog 用户余额变更
     * @return 用户余额变更集合
     */
    public List<UserBalanceLogListPo> selectAppUserBalanceLogList(AppUserBalanceLog appUserBalanceLog);

    /**
     * 获取累计提现
     *
     * @param po 查询条件
     * @return 累计提现
     */
    List<UserBalanceLogGetSumBalanceChangeReturnPo> getSumBalanceChange(UserBalanceLogGetSumBalanceChangePo po);

    /**
     * 用户查看今日完成游戏任务数
     *
     * @param userTbId 用户表id
     * @return 用户今日完成游戏任务数
     */
    Long getTodayCompleteGameTasks(@Param("userTbId") String userTbId);
}
