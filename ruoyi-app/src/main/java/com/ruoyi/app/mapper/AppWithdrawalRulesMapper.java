package com.ruoyi.app.mapper;

import java.util.List;
import com.ruoyi.app.domain.AppWithdrawalRules;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 提现规则Mapper接口
 *
 * @author ruoyi
 * @date 2025-09-29
 */
public interface AppWithdrawalRulesMapper extends BaseMapper<AppWithdrawalRules>
{

    /**
     * 查询提现规则列表
     *
     * @param appWithdrawalRules 提现规则
     * @return 提现规则集合
     */
    public List<AppWithdrawalRules> selectAppWithdrawalRulesList(AppWithdrawalRules appWithdrawalRules);

}
