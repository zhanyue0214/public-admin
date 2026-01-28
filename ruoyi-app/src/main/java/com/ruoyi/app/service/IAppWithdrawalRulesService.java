package com.ruoyi.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.domain.AppWithdrawalRules;
import com.ruoyi.app.po.redis.withdrawalRules.RedisWithdrawalRulesPo;
import com.ruoyi.app.vio.UpdateStatusVio;

import java.util.List;

/**
 * 提现规则Service接口
 *
 * @author ruoyi
 * @date 2025-09-29
 */
public interface IAppWithdrawalRulesService extends IService<AppWithdrawalRules> {
    /**
     * 查询提现规则
     *
     * @param id 提现规则主键
     * @return 提现规则
     */
    public AppWithdrawalRules selectAppWithdrawalRulesById(Long id);

    /**
     * 查询提现规则列表
     *
     * @param appWithdrawalRules 提现规则
     * @return 提现规则集合
     */
    public List<AppWithdrawalRules> selectAppWithdrawalRulesList(AppWithdrawalRules appWithdrawalRules);

    /**
     * 新增提现规则
     *
     * @param appWithdrawalRules 提现规则
     * @return 结果
     */
    public boolean insertAppWithdrawalRules(AppWithdrawalRules appWithdrawalRules);

    /**
     * 修改提现规则
     *
     * @param appWithdrawalRules 提现规则
     * @return 结果
     */
    public boolean updateAppWithdrawalRules(AppWithdrawalRules appWithdrawalRules);

    /**
     * 根据id获取数据
     *
     * @param id 提现规则主键
     * @return 提现规则
     */
    public AppWithdrawalRules getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的提现规则主键集合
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
     * 删除缓存信息
     */
    void delRedis();

    /**
     * 获取所有状态正常的列表
     *
     * @return 列表
     */
    List<RedisWithdrawalRulesPo> listAllByRedis();

}
