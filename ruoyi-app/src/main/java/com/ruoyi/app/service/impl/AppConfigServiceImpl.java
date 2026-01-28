package com.ruoyi.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.common.util.PublicUtils;
import com.ruoyi.app.domain.AppConfig;
import com.ruoyi.app.mapper.AppConfigMapper;
import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.po.redis.config.AppConfigPo;
import com.ruoyi.app.service.IAppConfigService;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.bean.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * 基础配置Service业务层处理
 *
 * @author ruoyi
 * @date 2025-04-18
 */
@Service
public class AppConfigServiceImpl extends ServiceImpl<AppConfigMapper, AppConfig> implements IAppConfigService {

    @Autowired
    private RedisCache redisCache;

    /**
     * 查询基础配置
     *
     * @return 基础配置
     */
    @Override
    public AppConfigPo getTb() {
        LambdaQueryWrapper<AppConfig> lamQ = new LambdaQueryWrapper<>();
        lamQ.orderByDesc(AppConfig::getCreateTime);
        List<AppConfig> list = this.list(lamQ);
        AppConfig config;
        if (CollectionUtils.isEmpty(list)) {
            config = new AppConfig();
        } else {
            config = list.get(0);
        }
        AppConfigPo po = new AppConfigPo();
        BeanUtils.copyProperties(config, po);
        return po;
    }

    @Override
    public AppConfigPo getByRedis() {
        AppConfigPo po = redisCache.getCacheObject(AppConst.REDIS_TB_CONFIG);
        if (ObjectUtils.isEmpty(po)) {
            po = this.getTb();
            if (!ObjectUtils.isEmpty(po)) {
                redisCache.setCacheObject(AppConst.REDIS_TB_CONFIG, po);
            } else {
                po = new AppConfigPo();
            }
        }
        return po;
    }

    @Override
    public void flushRedis(AppConfigPo po) {
        if (ObjectUtils.isEmpty(po)) {
            po = this.getTb();
        }
        if (!ObjectUtils.isEmpty(po)) {
            redisCache.setCacheObject(AppConst.REDIS_TB_CONFIG, po);
        }
    }

    /**
     * 修改基础配置
     *
     * @param po 基础配置
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateAppConfig(AppConfigPo po) {
        // 删除旧数据
        List<AppConfig> list = this.list(Wrappers.lambdaQuery());
        if (!CollectionUtils.isEmpty(list)) {
            this.removeBatchByIds(list);
        }
        // 保存新数据
        AppConfig config = new AppConfig();
        BeanUtils.copyProperties(po, config);
        config.setBackUrl(PublicUtils.checkAndSetUrl(config.getBackUrl()));
        if (!this.save(config)) {
            throw new RuntimeException("");
        }
        // 更新缓存
        this.flushRedis(po);
        return 1;
    }

    @Override
    public String getBackUrlByRedis() {
        AppConfigPo byRedis = this.getByRedis();
        return byRedis.getBackUrl();
    }

    @Override
    public String getServiceWeChatByRedis() {
        AppConfigPo byRedis = this.getByRedis();
        return byRedis.getServiceWeChat();
    }

    @Override
    public Boolean checkWithdrawalReviewAmount(BigDecimal amount) {
        if (ObjectUtils.isEmpty(amount)) {
            return AppConst.STATUS_FALSE_B;
        }
        AppConfigPo byRedis = this.getByRedis();
        BigDecimal withdrawalReviewAmount = byRedis.getWithdrawalReviewAmount();
        if (ObjectUtils.isEmpty(withdrawalReviewAmount)) {
            withdrawalReviewAmount = BigDecimal.ZERO;
        }
        return amount.compareTo(withdrawalReviewAmount) >= 0;
    }

    @Override
    public Boolean getUserTaskReviewStatus() {
        AppConfigPo byRedis = this.getByRedis();
        if (ObjectUtils.isEmpty(byRedis)) {
            return AppConst.STATUS_TRUE_B;
        }
        return AppConst.STATUS_TRUE.equals(byRedis.getUserTaskReviewStatus());
    }

    @Override
    public LabelValueMapListPo getJumpTypeMes() {
        return PublicUtils.getJumpTypeMes();
    }

}
