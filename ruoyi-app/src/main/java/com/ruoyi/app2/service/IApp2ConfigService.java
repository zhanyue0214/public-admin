package com.ruoyi.app2.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.vio.app2.config.App2ConfigUpdateVio;
import com.ruoyi.app2.domain.App2Config;
import com.ruoyi.app2.po.config.App2ConfigIndexPo;
import com.ruoyi.app2.po.config.App2ConfigPo;

/**
 * 小程序2基础配置Service接口
 *
 * @author ruoyi
 * @date 2025-10-22
 */
public interface IApp2ConfigService extends IService<App2Config> {

    /**
     * 查询基础配置
     *
     * @return 基础配置
     */
    App2Config getTb();

    App2Config getTbAndSetBackUrl();

    /**
     * 获取缓存信息，没有则查表并保存到缓存
     *
     * @return 基础配置
     */
    App2ConfigPo getByRedis();

    /**
     * 获取缓存用户端首页信息
     *
     * @return 结果
     */
    App2ConfigIndexPo getAppIndexByRedis();

    /**
     * 更新缓存
     *
     * @param config 新的缓存内容
     */
    App2ConfigPo flushRedis(App2Config config);

    /**
     * 修改基础配置
     *
     * @param vio 基础配置
     * @return 结果
     */
    int updateAppConfig(App2ConfigUpdateVio vio);

    /**
     * 获取后台地址
     *
     * @return 后台地址
     */
    String getBackUrlByRedis();

    /**
     * 是否需要实名认证
     *
     * @return 结果
     */
    Boolean getRealNameVerification();

}
