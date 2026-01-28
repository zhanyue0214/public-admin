package com.ruoyi.app4GameTrial.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app4GameTrial.domain.App4WithdrawalRules;
import com.ruoyi.app4GameTrial.po.redis.withdrawalRules.App4RedisWithdrawalRulesPo;

import java.util.List;

/**
 * 提现规则Service接口
 *
 * @author ruoyi
 * @date 2025-11-23
 */
public interface IApp4WithdrawalRulesService extends IService<App4WithdrawalRules> {
    /**
     * 查询提现规则
     *
     * @param id 提现规则主键
     * @return 提现规则
     */
    public App4WithdrawalRules selectApp4WithdrawalRulesById(Long id);

    /**
     * 查询提现规则列表
     *
     * @param app4WithdrawalRules 提现规则
     * @return 提现规则集合
     */
    public List<App4WithdrawalRules> selectApp4WithdrawalRulesList(App4WithdrawalRules app4WithdrawalRules);

    /**
     * 新增提现规则
     *
     * @param app4WithdrawalRules 提现规则
     * @return 结果
     */
    public boolean insertApp4WithdrawalRules(App4WithdrawalRules app4WithdrawalRules);

    /**
     * 修改提现规则
     *
     * @param app4WithdrawalRules 提现规则
     * @return 结果
     */
    public boolean updateApp4WithdrawalRules(App4WithdrawalRules app4WithdrawalRules);

    /**
     * 根据id获取数据
     *
     * @param id 提现规则主键
     * @return 提现规则
     */
    public App4WithdrawalRules getMesById(Long id);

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
    List<App4RedisWithdrawalRulesPo> listAllByRedis();

}
