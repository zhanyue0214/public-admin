package com.ruoyi.app.service;


import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.po.app.agreement.GetAgreementByKeyPo;
import com.ruoyi.app.po.app.openInterface.GetPageMesPo;
import com.ruoyi.app.po.app.userTask.UserTaskGetUserTaskListPo;
import com.ruoyi.app.po.redis.taskType.RedisTaskTypePo;
import com.ruoyi.app.po.redis.withdrawalRules.RedisWithdrawalRulesPo;
import com.ruoyi.app.vio.PageParamVio;
import com.ruoyi.app.vio.app.openInterface.GetAgreementByKeyVio;
import com.ruoyi.app.vio.app.openInterface.GetPageMesVio;

import java.util.List;

/**
 * 移动端用户Service接口
 *
 * @author i
 * @date 2024-02-07
 */
public interface IAppService {

    /**
     * 获取页面配置
     *
     * @return 配置
     */
    GetPageMesPo getPageMesByRedis(GetPageMesVio vio);


    /**
     * 获取提现规则列表
     *
     * @return 列表
     */
    List<RedisWithdrawalRulesPo> getWithdrawalRulesList();

    /**
     * 获取任务类型列表
     *
     * @return 列表
     */
    List<RedisTaskTypePo> getTaskTypeList();

    /**
     * 获取协议
     *
     * @param vio 协议key
     * @return 协议内容
     */
    GetAgreementByKeyPo getAgreementByKey(GetAgreementByKeyVio vio);

    /**
     * 分页获取任务列表
     *
     * @param vio 分页条件
     * @return 分页数据
     */
    List<UserTaskGetUserTaskListPo> getUserTaskList(PageParamVio vio);

    /**
     * 获取任务状态，过滤草稿
     *
     * @return 列表
     */
    LabelValueMapListPo getUserTaskStatusList();

    /**
     * 查询任务重复类型列表
     *
     * @return 列表
     */
    LabelValueMapListPo getUserTaskFrequencyMes();

}
