package com.ruoyi.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.domain.AppTaskRewardConfig;
import com.ruoyi.app.po.redis.taskWardConfig.config.RedisTaskRewardConfigPo;

import java.math.BigDecimal;

/**
 * 基础配置Service接口
 *
 * @author ruoyi
 * @date 2025-04-18
 */
public interface IAppTaskRewardConfigService extends IService<AppTaskRewardConfig> {
    /**
     * 查询基础配置
     *
     * @return 基础配置
     */
    public RedisTaskRewardConfigPo getTb();

    /**
     * 获取缓存信息，没有则查表并保存到缓存
     *
     * @return 基础配置
     */
    public RedisTaskRewardConfigPo getByRedis();

    /**
     * 更新缓存
     *
     * @param po 新的缓存内容
     */
    public void flushRedis(RedisTaskRewardConfigPo po);

    /**
     * 修改基础配置
     *
     * @param po 基础配置
     * @return 结果
     */
    public int updateAppConfig(RedisTaskRewardConfigPo po);

    /**
     * 根据类型获取佣金金额,为空返回0.01
     *
     * @param type 任务类型
     * @return 佣金金额
     */
    BigDecimal getCommissionByType(String type);

}
