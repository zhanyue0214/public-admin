package com.ruoyi.app4GameTrial.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.po.app.LabelValuePo;
import com.ruoyi.app4GameTrial.domain.App4GameTrialAdType;
import com.ruoyi.app4GameTrial.mapper.App4GameTrialAdTypeMapper;
import com.ruoyi.app4GameTrial.service.IApp4GameTrialAdTypeService;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.redis.RedisCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 广告类型Service业务层处理
 *
 * @author ruoyi
 * @date 2025-11-16
 */
@Service
public class App4GameTrialAdTypeServiceImpl extends ServiceImpl<App4GameTrialAdTypeMapper, App4GameTrialAdType> implements IApp4GameTrialAdTypeService {

    @Autowired
    private RedisCache redisCache;

    /**
     * 查询广告类型
     *
     * @param id 广告类型主键
     * @return 广告类型
     */
    @Override
    public App4GameTrialAdType selectApp4GameTrialAdTypeById(Long id) {
        return this.getMesById(id);
    }

    /**
     * 查询广告类型列表
     *
     * @param app4GameTrialAdType 广告类型
     * @return 广告类型
     */
    @Override
    public List<App4GameTrialAdType> selectApp4GameTrialAdTypeList(App4GameTrialAdType app4GameTrialAdType) {
        return this.getBaseMapper().selectApp4GameTrialAdTypeList(app4GameTrialAdType);
    }

    /**
     * 新增广告类型
     *
     * @param app4GameTrialAdType 广告类型
     * @return 结果
     */
    @Override
    public boolean insertApp4GameTrialAdType(App4GameTrialAdType app4GameTrialAdType) {
        this.saveCheck(app4GameTrialAdType);
        boolean save = this.save(app4GameTrialAdType);
        delRedis();
        return save;
    }

    /**
     * 修改广告类型
     *
     * @param app4GameTrialAdType 广告类型
     * @return 结果
     */
    @Override
    public boolean updateApp4GameTrialAdType(App4GameTrialAdType app4GameTrialAdType) {
        this.saveCheck(app4GameTrialAdType);
        boolean b = this.updateById(app4GameTrialAdType);
        delRedis();
        return b;
    }

    /**
     * 根据id获取数据
     *
     * @param id 广告类型主键
     * @return 广告类型
     */
    @Override
    public App4GameTrialAdType getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        App4GameTrialAdType byId = this.getById(id);
        if (ObjectUtils.isEmpty(byId)) {
            throw new RuntimeException("未找到对应数据");
        }
        return byId;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteByIds(Long[] ids) {
        boolean b = this.removeBatchByIds(Arrays.asList(ids));
        delRedis();
        return b;
    }

    @Override
    public List<LabelValuePo> getByRedis() {
        List<LabelValuePo> pos = redisCache.getCacheObject(AppConst.REDIS_APP4_GAME_TRIAL_AD_TYPE);
        if (null != pos) {
            return pos;
        }
        pos = new ArrayList<>();
        LambdaQueryWrapper<App4GameTrialAdType> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(App4GameTrialAdType::getDelFlag, AppConst.IS_DEL_FALSE);
        lamQ.orderByDesc(App4GameTrialAdType::getSort);
        lamQ.orderByDesc(App4GameTrialAdType::getCreateTime);
        lamQ.select(App4GameTrialAdType::getCodeMes, App4GameTrialAdType::getName);
        List<App4GameTrialAdType> list = this.list(lamQ);
        if (!CollectionUtils.isEmpty(list)) {
            for (App4GameTrialAdType app4GameTrialAdType : list) {
                pos.add(new LabelValuePo(app4GameTrialAdType.getName(), app4GameTrialAdType.getCodeMes()));
            }
        }
        redisCache.setCacheObject(AppConst.REDIS_APP4_GAME_TRIAL_AD_TYPE, pos);
        return pos;
    }

    @Override
    public void delRedis() {
        redisCache.deleteObject(AppConst.REDIS_APP4_GAME_TRIAL_AD_TYPE);
    }

    /**
     * 校验名称或值是否可以使用
     *
     * @param app4GameTrialAdType 校验对象
     */
    private void saveCheck(App4GameTrialAdType app4GameTrialAdType) {
        LambdaQueryWrapper<App4GameTrialAdType> lamQ = Wrappers.lambdaQuery();
        if (!ObjectUtils.isEmpty(app4GameTrialAdType.getId())) {
            lamQ.ne(App4GameTrialAdType::getId, app4GameTrialAdType.getId());
        }
        lamQ.and(a -> a.eq(App4GameTrialAdType::getName, app4GameTrialAdType.getName()).or().eq(App4GameTrialAdType::getCodeMes, app4GameTrialAdType.getCodeMes()));
        if (this.count(lamQ) > 0) {
            throw new RuntimeException("名称或值已被使用");
        }
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<App4GameTrialAdType> getLamQ() {
        LambdaQueryWrapper<App4GameTrialAdType> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(App4GameTrialAdType::getCreateTime);
        return lamQ;
    }

}
