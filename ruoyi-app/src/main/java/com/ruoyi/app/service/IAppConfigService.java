package com.ruoyi.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.domain.AppConfig;
import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.po.redis.config.AppConfigPo;

import java.math.BigDecimal;

/**
 * 基础配置Service接口
 *
 * @author ruoyi
 * @date 2025-04-18
 */
public interface IAppConfigService extends IService<AppConfig> {
    /**
     * 查询基础配置
     *
     * @return 基础配置
     */
    public AppConfigPo getTb();

    /**
     * 获取缓存信息，没有则查表并保存到缓存
     *
     * @return 基础配置
     */
    public AppConfigPo getByRedis();

    /**
     * 更新缓存
     *
     * @param po 新的缓存内容
     */
    public void flushRedis(AppConfigPo po);

    /**
     * 修改基础配置
     *
     * @param po 基础配置
     * @return 结果
     */
    public int updateAppConfig(AppConfigPo po);

    /**
     * 获取后台地址
     *
     * @return 后台地址
     */
    String getBackUrlByRedis();

    /**
     * 获取客服微信
     *
     * @return 客服微信
     */
    String getServiceWeChatByRedis();

    /**
     * 校验提现是否需要审核
     *
     * @param amount 提现金额
     * @return true-需要审核，false-不需要审核
     */
    Boolean checkWithdrawalReviewAmount(BigDecimal amount);

    /**
     * 获取默认高佣任务是否审核
     *
     * @return 是否需要审核
     */
    Boolean getUserTaskReviewStatus();

    /**
     * 获取跳转类型列表
     *
     * @return 列表
     */
    LabelValueMapListPo getJumpTypeMes();

}
