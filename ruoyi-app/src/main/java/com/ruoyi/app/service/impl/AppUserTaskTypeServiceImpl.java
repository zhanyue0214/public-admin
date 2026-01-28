package com.ruoyi.app.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.domain.AppUserTaskType;
import com.ruoyi.app.mapper.AppTaskTypeMapper;
import com.ruoyi.app.po.redis.taskType.RedisTaskTypePo;
import com.ruoyi.app.service.IAppUserTaskTypeService;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.redis.RedisCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 任务类型Service业务层处理
 *
 * @author ruoyi
 * @date 2025-10-01
 */
@Service
public class AppUserTaskTypeServiceImpl extends ServiceImpl<AppTaskTypeMapper, AppUserTaskType> implements IAppUserTaskTypeService {

    @Autowired
    private RedisCache redisCache;

    /**
     * 查询任务类型
     *
     * @param id 任务类型主键
     * @return 任务类型
     */
    @Override
    public AppUserTaskType selectAppTaskTypeById(Long id) {
        return this.getMesById(id);
    }

    /**
     * 查询任务类型列表
     *
     * @param appTaskType 任务类型
     * @return 任务类型
     */
    @Override
    public List<AppUserTaskType> selectAppTaskTypeList(AppUserTaskType appTaskType) {
        return this.getBaseMapper().selectAppTaskTypeList(appTaskType);
    }

    /**
     * 新增任务类型
     *
     * @param appTaskType 任务类型
     * @return 结果
     */
    @Override
    public boolean insertAppTaskType(AppUserTaskType appTaskType) {
        boolean save = this.save(appTaskType);
        this.delRedis();
        return save;
    }

    /**
     * 修改任务类型
     *
     * @param appTaskType 任务类型
     * @return 结果
     */
    @Override
    public boolean updateAppTaskType(AppUserTaskType appTaskType) {
        boolean b = this.updateById(appTaskType);
        this.delRedis();
        return b;
    }

    /**
     * 根据id获取数据
     *
     * @param id 任务类型主键
     * @return 任务类型
     */
    @Override
    public AppUserTaskType getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        AppUserTaskType byId = this.getById(id);
        if (ObjectUtils.isEmpty(byId)) {
            throw new RuntimeException("未找到对应数据");
        }
        return byId;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteByIds(Long[] ids) {
        return this.removeBatchByIds(Arrays.asList(ids));
    }

    @Override
    public boolean updateStatus(UpdateStatusVio vio) {
        LambdaUpdateWrapper<AppUserTaskType> lamU = new LambdaUpdateWrapper<>();
        lamU.eq(AppUserTaskType::getId, vio.getId());
        lamU.set(AppUserTaskType::getStatus, vio.getStatus());
        lamU.setSql("version=version+1");
        boolean update = this.update(lamU);
        this.delRedis();
        return update;
    }

    @Override
    public void delRedis() {
        redisCache.deleteObject(AppConst.REDIS_LIST_USER_TASK_TYPE);
    }

    @Override
    public List<RedisTaskTypePo> listAllByRedis() {
        List<RedisTaskTypePo> pos = redisCache.getCacheObject(AppConst.REDIS_LIST_USER_TASK_TYPE);
        if (null != pos) {
            return pos;
        }
        LambdaQueryWrapper<AppUserTaskType> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppUserTaskType::getDelFlag, AppConst.IS_DEL_FALSE);
        lamQ.eq(AppUserTaskType::getStatus, AppConst.STATUS_TRUE_B);
        lamQ.orderByDesc(AppUserTaskType::getSort);
        lamQ.orderByAsc(AppUserTaskType::getCreateTime);
        lamQ.select(AppUserTaskType::getId, AppUserTaskType::getName, AppUserTaskType::getIcon, AppUserTaskType::getColorBg);
        List<AppUserTaskType> list = this.list(lamQ);
        if (CollectionUtils.isEmpty(list)) {
            return new ArrayList<>();
        }
        pos = JSONArray.parseArray(JSONArray.toJSONString(list), RedisTaskTypePo.class);
        redisCache.setCacheObject(AppConst.REDIS_LIST_USER_TASK_TYPE, pos);
        return pos;
    }

}
