package com.ruoyi.app4GameTrial.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.app.po.app.userBalanceLog.UserBalanceLogGetSumBalanceChangePo;
import com.ruoyi.app.po.app.userBalanceLog.UserBalanceLogGetSumBalanceChangeReturnPo;
import com.ruoyi.app4GameTrial.domain.App4UserBalanceLog;

import java.util.List;

/**
 * 用户余额变更Mapper接口
 *
 * @author ruoyi
 * @date 2025-11-24
 */
public interface App4UserBalanceLogMapper extends BaseMapper<App4UserBalanceLog> {

    /**
     * 查询用户余额变更列表
     *
     * @param app4UserBalanceLog 用户余额变更
     * @return 用户余额变更集合
     */
    public List<App4UserBalanceLog> selectApp4UserBalanceLogList(App4UserBalanceLog app4UserBalanceLog);

    /**
     * 获取累计提现
     *
     * @param po 查询条件
     * @return 累计提现
     */
    List<UserBalanceLogGetSumBalanceChangeReturnPo> getSumBalanceChange(UserBalanceLogGetSumBalanceChangePo po);
}
