package com.ruoyi.app4GameTrial.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.app4GameTrial.domain.App4WithdrawalRules;

import java.util.List;

/**
 * 提现规则Mapper接口
 *
 * @author ruoyi
 * @date 2025-11-23
 */
public interface App4WithdrawalRulesMapper extends BaseMapper<App4WithdrawalRules> {

    /**
     * 查询提现规则列表
     *
     * @param app4WithdrawalRules 提现规则
     * @return 提现规则集合
     */
    public List<App4WithdrawalRules> selectApp4WithdrawalRulesList(App4WithdrawalRules app4WithdrawalRules);

}
