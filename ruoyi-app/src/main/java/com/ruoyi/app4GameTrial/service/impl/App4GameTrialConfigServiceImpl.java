package com.ruoyi.app4GameTrial.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app4GameTrial.domain.App4GameTrialConfig;
import com.ruoyi.app4GameTrial.mapper.App4GameTrialConfigMapper;
import com.ruoyi.app4GameTrial.po.config.App4GameTrialConfigPo;
import com.ruoyi.app4GameTrial.service.IApp4GameTrialConfigService;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 游戏管理基础配置Service业务层处理
 *
 * @author ruoyi
 * @date 2025-11-13
 */
@Service
public class App4GameTrialConfigServiceImpl extends ServiceImpl<App4GameTrialConfigMapper, App4GameTrialConfig> implements IApp4GameTrialConfigService {

    @Autowired
    private RedisCache redisCache;

    /**
     * 查询基础配置
     *
     * @return 基础配置
     */
    @Override
    public App4GameTrialConfigPo getTb() {
        LambdaQueryWrapper<App4GameTrialConfig> lamQ = new LambdaQueryWrapper<>();
        lamQ.orderByDesc(App4GameTrialConfig::getCreateTime);
        List<App4GameTrialConfig> list = this.list(lamQ);
        App4GameTrialConfig config;
        if (CollectionUtils.isEmpty(list)) {
            config = new App4GameTrialConfig();
        } else {
            config = list.get(0);
        }
        App4GameTrialConfigPo po = new App4GameTrialConfigPo();
        BeanUtils.copyProperties(config, po);
        return po;
    }

    @Override
    public App4GameTrialConfigPo getByRedis() {
        App4GameTrialConfigPo po = redisCache.getCacheObject(AppConst.APP3_REDIS_GAME_TRIAL_CONFIG);
        if (ObjectUtils.isEmpty(po)) {
            po = this.getTb();
            if (!ObjectUtils.isEmpty(po)) {
                redisCache.setCacheObject(AppConst.APP3_REDIS_GAME_TRIAL_CONFIG, po);
            } else {
                po = new App4GameTrialConfigPo();
            }
        }
        return po;
    }

    @Override
    public void flushRedis(App4GameTrialConfigPo po) {
        if (ObjectUtils.isEmpty(po)) {
            po = this.getTb();
        }
        if (!ObjectUtils.isEmpty(po)) {
            redisCache.setCacheObject(AppConst.APP3_REDIS_GAME_TRIAL_CONFIG, po);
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
    public int updateAppConfig(App4GameTrialConfigPo po) {
        // 删除旧数据
        List<App4GameTrialConfig> list = this.list(Wrappers.lambdaQuery());
        if (!CollectionUtils.isEmpty(list)) {
            this.removeBatchByIds(list);
        }
        // 保存新数据
        App4GameTrialConfig config = new App4GameTrialConfig();
        BeanUtils.copyProperties(po, config);
        if (!this.save(config)) {
            throw new RuntimeException("");
        }
        // 更新缓存
        this.flushRedis(po);
        return 1;
    }

    @Override
    public boolean getRealNameVerification() {
        App4GameTrialConfigPo byRedis = this.getByRedis();
        if (ObjectUtils.isEmpty(byRedis)) {
            return false;
        }
        String realNameVerification = byRedis.getRealNameVerification();
        if (StringUtils.isEmpty(realNameVerification)) {
            return false;
        }
        return AppConst.STATUS_TRUE.equals(realNameVerification);
    }

}
