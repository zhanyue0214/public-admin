package com.ruoyi.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.domain.AppTaskRewardConfig;
import com.ruoyi.app.mapper.AppTaskRewardConfigMapper;
import com.ruoyi.app.po.redis.taskWardConfig.config.RedisTaskRewardConfigPo;
import com.ruoyi.app.service.IAppTaskRewardConfigService;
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
public class AppTaskRewardConfigServiceImpl extends ServiceImpl<AppTaskRewardConfigMapper, AppTaskRewardConfig> implements IAppTaskRewardConfigService {

    @Autowired
    private RedisCache redisCache;

    /**
     * 查询基础配置
     *
     * @return 基础配置
     */
    @Override
    public RedisTaskRewardConfigPo getTb() {
        LambdaQueryWrapper<AppTaskRewardConfig> lamQ = new LambdaQueryWrapper<>();
        lamQ.orderByDesc(AppTaskRewardConfig::getCreateTime);
        List<AppTaskRewardConfig> list = this.list(lamQ);
        AppTaskRewardConfig config;
        if (CollectionUtils.isEmpty(list)) {
            config = new AppTaskRewardConfig();
        } else {
            config = list.get(0);
        }
        RedisTaskRewardConfigPo po = new RedisTaskRewardConfigPo();
        BeanUtils.copyProperties(config, po);
        return po;
    }

    @Override
    public RedisTaskRewardConfigPo getByRedis() {
        RedisTaskRewardConfigPo po = redisCache.getCacheObject(AppConst.REDIS_TB_TASK_REWARD_CONFIG);
        if (ObjectUtils.isEmpty(po)) {
            po = this.getTb();
            if (!ObjectUtils.isEmpty(po)) {
                redisCache.setCacheObject(AppConst.REDIS_TB_TASK_REWARD_CONFIG, po);
            } else {
                po = new RedisTaskRewardConfigPo();
            }
        }
        return po;
    }

    @Override
    public void flushRedis(RedisTaskRewardConfigPo po) {
        if (ObjectUtils.isEmpty(po)) {
            po = this.getTb();
        }
        if (!ObjectUtils.isEmpty(po)) {
            redisCache.setCacheObject(AppConst.REDIS_TB_TASK_REWARD_CONFIG, po);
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
    public int updateAppConfig(RedisTaskRewardConfigPo po) {
        // 数据校验
        AppTaskRewardConfig config = new AppTaskRewardConfig();
        BeanUtils.copyProperties(po, config);
        // 入参校验
        this.updateCheck(config);
        // 删除旧数据
        List<AppTaskRewardConfig> list = this.list(Wrappers.lambdaQuery());
        if (!CollectionUtils.isEmpty(list)) {
            this.removeBatchByIds(list);
        }
        if (!this.save(config)) {
            throw new RuntimeException("更新失败");
        }
        // 更新缓存
        this.flushRedis(po);
        return 1;
    }

    @Override
    public BigDecimal getCommissionByType(String type) {
        if (ObjectUtils.isEmpty(type)) {
            return new BigDecimal("0.01");
        }
        RedisTaskRewardConfigPo byRedis = this.getByRedis();
        if (ObjectUtils.isEmpty(byRedis)) {
            return new BigDecimal("0.01");
        }
        BigDecimal commission = null;
        switch (type) {
            case AppConst.AD_TYPE_1:
                if (!ObjectUtils.isEmpty(byRedis.getAd1Commission())) {
                    commission = byRedis.getAd1Commission();
                }
                break;
            case AppConst.AD_TYPE_2:
                if (!ObjectUtils.isEmpty(byRedis.getAd2Commission())) {
                    commission = byRedis.getAd2Commission();
                }
                break;
            case AppConst.AD_TYPE_3:
                if (!ObjectUtils.isEmpty(byRedis.getAd3Commission())) {
                    commission = byRedis.getAd3Commission();
                }
                break;
            case AppConst.AD_TYPE_4:
                if (!ObjectUtils.isEmpty(byRedis.getAd4Commission())) {
                    commission = byRedis.getAd4Commission();
                }
                break;
            case AppConst.AD_TYPE_5:
                if (!ObjectUtils.isEmpty(byRedis.getAd5Commission())) {
                    commission = byRedis.getAd5Commission();
                }
                break;
            case AppConst.AD_TYPE_6:
                if (!ObjectUtils.isEmpty(byRedis.getAd6Commission())) {
                    commission = byRedis.getAd6Commission();
                }
                break;
            default:
                break;
        }
        if (ObjectUtils.isEmpty(commission)) {
            commission = new BigDecimal("0.01");
        }
        return commission;
    }

    /**
     * 更新前的校验
     *
     * @param config 配置
     */
    private void updateCheck(AppTaskRewardConfig config) {
        if (config.getAd1Status() && ObjectUtils.isEmpty(config.getAd1Commission())) {
            throw new RuntimeException("请输入图文广告佣金");
        }
        if (config.getAd2Status() && ObjectUtils.isEmpty(config.getAd2Commission())) {
            throw new RuntimeException("请输入信息流广告佣金");
        }
        if (config.getAd3Status() && ObjectUtils.isEmpty(config.getAd3Commission())) {
            throw new RuntimeException("请输入全屏广告佣金");
        }
        if (config.getAd4Status() && ObjectUtils.isEmpty(config.getAd4Commission())) {
            throw new RuntimeException("请输入激励广告佣金");
        }
        if (config.getAd5Status() && ObjectUtils.isEmpty(config.getAd5Commission())) {
            throw new RuntimeException("请输入任务广告佣金");
        }
        if (config.getAd6Status() && ObjectUtils.isEmpty(config.getAd6Commission())) {
            throw new RuntimeException("请输入插屏广告佣金");
        }
    }


}
