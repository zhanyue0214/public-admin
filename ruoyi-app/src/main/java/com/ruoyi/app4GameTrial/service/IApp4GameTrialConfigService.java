package com.ruoyi.app4GameTrial.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app4GameTrial.domain.App4GameTrialConfig;
import com.ruoyi.app4GameTrial.po.config.App4GameTrialConfigPo;

/**
 * 游戏管理基础配置Service接口
 *
 * @author ruoyi
 * @date 2025-11-13
 */
public interface IApp4GameTrialConfigService extends IService<App4GameTrialConfig> {

    App4GameTrialConfigPo getTb();

    /**
     * 获取缓存信息，没有则查表并保存到缓存
     *
     * @return 基础配置
     */
    public App4GameTrialConfigPo getByRedis();

    /**
     * 更新缓存
     *
     * @param po 新的缓存内容
     */
    public void flushRedis(App4GameTrialConfigPo po);

    /**
     * 修改基础配置
     *
     * @param po 基础配置
     * @return 结果
     */
    public int updateAppConfig(App4GameTrialConfigPo po);

    /**
     * 获取实名认证是否需要审核
     *
     * @return 是否需要审核
     */
    boolean getRealNameVerification();


}
