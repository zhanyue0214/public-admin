package com.ruoyi.h5Jump.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.po.app.IdNamePo;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.h5Jump.domain.AppH5LaXinForm;
import com.ruoyi.h5Jump.mapper.AppH5LaXinFormMapper;
import com.ruoyi.h5Jump.po.h5LaXinForm.AppH5LaXinFormGetUseRelIdListPo;
import com.ruoyi.h5Jump.po.h5LaXinForm.AppH5LaXinFormRedisPo;
import com.ruoyi.h5Jump.service.IAppH5LaXinFormSelectService;
import com.ruoyi.h5Jump.service.IAppH5LaXinFormService;
import com.ruoyi.h5Jump.vio.h5LaXin.AppH5LaXinAddFormInputVio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * H5落地页单内容Service业务层处理
 *
 * @author ruoyi
 * @date 2025-11-09
 */
@Service
public class AppH5LaXinFormServiceImpl extends ServiceImpl<AppH5LaXinFormMapper, AppH5LaXinForm> implements IAppH5LaXinFormService {

    @Autowired
    private RedisCache redisCache;
    @Autowired
    private IAppH5LaXinFormSelectService appH5LaXinFormSelectService;

    /**
     * 查询H5落地页单内容
     *
     * @param id H5落地页单内容主键
     * @return H5落地页单内容
     */
    @Override
    public AppH5LaXinForm selectAppH5LaXinFormById(Long id) {
        return this.getMesById(id);
    }

    /**
     * 查询H5落地页单内容列表
     *
     * @param appH5LaXinForm H5落地页单内容
     * @return H5落地页单内容
     */
    @Override
    public List<AppH5LaXinForm> selectAppH5LaXinFormList(AppH5LaXinForm appH5LaXinForm) {
        return this.getBaseMapper().selectAppH5LaXinFormList(appH5LaXinForm);
    }

    /**
     * 新增H5落地页单内容
     *
     * @param appH5LaXinForm H5落地页单内容
     * @return 结果
     */
    @Override
    public boolean insertAppH5LaXinForm(AppH5LaXinForm appH5LaXinForm) {
        return this.save(appH5LaXinForm);
    }

    /**
     * 修改H5落地页单内容
     *
     * @param appH5LaXinForm H5落地页单内容
     * @return 结果
     */
    @Override
    public boolean updateAppH5LaXinForm(AppH5LaXinForm appH5LaXinForm) {
        boolean b = this.updateById(appH5LaXinForm);
        this.delRedis(appH5LaXinForm.getId());
        return b;
    }

    /**
     * 根据id获取数据
     *
     * @param id H5落地页单内容主键
     * @return H5落地页单内容
     */
    @Override
    public AppH5LaXinForm getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        AppH5LaXinForm byId = this.getById(id);
        if (ObjectUtils.isEmpty(byId)) {
            throw new RuntimeException("未找到对应数据");
        }
        return byId;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteByIds(Long[] ids) {
        boolean b = this.removeBatchByIds(Arrays.asList(ids));
        for (Long id : ids) {
            this.delRedis(id);
        }
        return b;


    }

    @Override
    public boolean updateStatus(UpdateStatusVio vio) {
        LambdaUpdateWrapper<AppH5LaXinForm> lamU = new LambdaUpdateWrapper<>();
        lamU.eq(AppH5LaXinForm::getId, vio.getId());
        lamU.set(AppH5LaXinForm::getStatus, vio.getStatus());
        lamU.setSql("version=version+1");
        boolean update = this.update(lamU);
        this.delRedis(vio.getId());
        return update;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void flushMeshMes(Long h5LaXinId, List<AppH5LaXinAddFormInputVio> formInputList) {
        if (ObjectUtils.isEmpty(h5LaXinId)) {
            throw new RuntimeException("参数丢失");
        }
        List<Long> saveIdList = new ArrayList<>();
        for (AppH5LaXinAddFormInputVio appH5LaXinAddFormInputVio : formInputList) {
            if (ObjectUtils.isEmpty(appH5LaXinAddFormInputVio.getId())) {
                continue;
            }
            saveIdList.add(appH5LaXinAddFormInputVio.getId());
        }
        // 删除旧数据
        this.deleteMeshMesByLaXinId(h5LaXinId, saveIdList);
        // 保存新数据
        List<AppH5LaXinForm> addList = new ArrayList<>();
        List<AppH5LaXinForm> updateList = new ArrayList<>();
        for (int i = 0, len = formInputList.size(); i < len; i++) {
            AppH5LaXinAddFormInputVio appH5LaXinAddFormInputVio = formInputList.get(i);
            AppH5LaXinForm appH5LaXinForm = new AppH5LaXinForm();
            BeanUtils.copyProperties(appH5LaXinAddFormInputVio, appH5LaXinForm);
            appH5LaXinForm.setLaXinId(h5LaXinId);
            appH5LaXinForm.setStatus(AppConst.STATUS_TRUE);
            appH5LaXinForm.setSort((long) (formInputList.size() - i));
            if (AppConst.H5_LA_XIN_INPUT_TYPE_4.equals(appH5LaXinAddFormInputVio.getValueType())) {
                // 下拉框
                if (ObjectUtils.isEmpty(appH5LaXinForm.getRelId())) {
                    throw new RuntimeException("参数异常");
                }
            } else {
                appH5LaXinForm.setRelId(null);
            }
            if (ObjectUtils.isEmpty(appH5LaXinAddFormInputVio.getId())) {
                addList.add(appH5LaXinForm);
            } else {
                updateList.add(appH5LaXinForm);
            }
        }
        this.saveBatch(addList);
        this.updateBatchById(updateList);
        this.delRedis(h5LaXinId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteMeshMesByLaXinId(Long h5LaXinId, List<Long> saveIdList) {
        if (ObjectUtils.isEmpty(h5LaXinId)) {
            throw new RuntimeException("参数不完整");
        }
        LambdaUpdateWrapper<AppH5LaXinForm> lamU = Wrappers.lambdaUpdate();
        lamU.eq(AppH5LaXinForm::getLaXinId, h5LaXinId);
        if(!CollectionUtils.isEmpty(saveIdList)){
            lamU.notIn(AppH5LaXinForm::getId, saveIdList);
        }
        this.remove(lamU);
        this.delRedis(h5LaXinId);
    }

    @Override
    public List<AppH5LaXinAddFormInputVio> getFormInputListByLaXinId(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("参数不完整");
        }
        LambdaQueryWrapper<AppH5LaXinForm> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppH5LaXinForm::getLaXinId, id);
        lamQ.orderByDesc(AppH5LaXinForm::getSort);
        lamQ.orderByDesc(AppH5LaXinForm::getCreateTime);
        List<AppH5LaXinForm> list = this.list(lamQ);
        return JSONArray.parseArray(JSONObject.toJSONString(list), AppH5LaXinAddFormInputVio.class);
    }

    @Override
    public List<AppH5LaXinFormRedisPo> getRedisByLaXinId(Long h5LaXinId) {
        String key = this.getRedisKeyByLaXinId(h5LaXinId);
        List<AppH5LaXinFormRedisPo> pos = redisCache.getCacheObject(key);
        if (CollectionUtils.isEmpty(pos)) {
            pos = new ArrayList<>();
            LambdaQueryWrapper<AppH5LaXinForm> lamQ = Wrappers.lambdaQuery();
            lamQ.eq(AppH5LaXinForm::getLaXinId, h5LaXinId);
            lamQ.eq(AppH5LaXinForm::getStatus, AppConst.STATUS_TRUE);
            lamQ.orderByDesc(AppH5LaXinForm::getSort);
            lamQ.orderByDesc(AppH5LaXinForm::getCreateTime);
            List<AppH5LaXinForm> list = this.list(lamQ);
            if (!CollectionUtils.isEmpty(list)) {
                for (AppH5LaXinForm appH5LaXinForm : list) {
                    AppH5LaXinFormRedisPo po = new AppH5LaXinFormRedisPo();
                    po.setId(appH5LaXinForm.getId());
                    po.setName(appH5LaXinForm.getName());
                    po.setValueType(appH5LaXinForm.getValueType());
                    po.setNotNull(appH5LaXinForm.getNotNull());
                    if (AppConst.H5_LA_XIN_INPUT_TYPE_4.equals(appH5LaXinForm.getValueType())) {
                        po.setSelectList(this.appH5LaXinFormSelectService.getSelectListByRelId(appH5LaXinForm.getRelId()));
                    }
                    pos.add(po);
                }
            }
            // 有效期1天
            redisCache.setCacheObject(key, pos, 1, TimeUnit.DAYS);
        } else {
            // 1天内有人访问就续期
            redisCache.expire(key, 1, TimeUnit.DAYS);
        }
        return pos;
    }

    @Override
    public void delRedis(Long h5LaXinId) {
        redisCache.deleteObject(this.getRedisKeyByLaXinId(h5LaXinId));
    }

    @Override
    public List<AppH5LaXinFormGetUseRelIdListPo> getUseByRelIdList(Long[] relIds) {
        List<Long> relIdList = Arrays.asList(relIds);
        List<AppH5LaXinFormGetUseRelIdListPo> pos = new ArrayList<>();
        if (CollectionUtils.isEmpty(relIdList)) {
            return pos;
        }
        return this.getBaseMapper().getUseRelIdList(relIdList);
    }

    @Override
    public List<AppH5LaXinFormGetUseRelIdListPo> getUseByRelId(Long relIds) {
        Long[] relIdList = new Long[]{relIds};
        return this.getUseByRelIdList(relIdList);
    }

    @Override
    public Map<String, String> getNameMapByIdSet(Set<String> ids) {
        Map<String, String> map = new HashMap<>();
        if (!CollectionUtils.isEmpty(ids)) {
            LambdaQueryWrapper<AppH5LaXinForm> lamQ = Wrappers.lambdaQuery();
            lamQ.in(AppH5LaXinForm::getId, ids);
            lamQ.select(AppH5LaXinForm::getId, AppH5LaXinForm::getName);
            List<AppH5LaXinForm> list = this.list(lamQ);
            for (AppH5LaXinForm appH5LaXinForm : list) {
                map.put(appH5LaXinForm.getId().toString(), appH5LaXinForm.getName());
            }
        }
        return map;
    }

    @Override
    public List<IdNamePo> getIdNameListByLaXinId(Long id) {
        LambdaQueryWrapper<AppH5LaXinForm> lamQ = this.getLamQ();
        lamQ.eq(AppH5LaXinForm::getLaXinId, id);
        lamQ.select(AppH5LaXinForm::getId, AppH5LaXinForm::getName);
        List<AppH5LaXinForm> list = this.list(lamQ);
        return list.stream().map(appH5LaXin -> {
            IdNamePo po = new IdNamePo();
            po.setId(appH5LaXin.getId());
            po.setName(appH5LaXin.getName());
            return po;
        }).collect(Collectors.toList());
    }

    private String getRedisKeyByLaXinId(Long h5LaXinId) {
        if (ObjectUtils.isEmpty(h5LaXinId)) {
            throw new RuntimeException("落地页id不能为空");
        }
        return AppConst.REDIS_TB_H5_LA_XIN_FORM + h5LaXinId;
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<AppH5LaXinForm> getLamQ() {
        LambdaQueryWrapper<AppH5LaXinForm> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(AppH5LaXinForm::getSort);
        lamQ.orderByDesc(AppH5LaXinForm::getCreateTime);
        return lamQ;
    }

}
