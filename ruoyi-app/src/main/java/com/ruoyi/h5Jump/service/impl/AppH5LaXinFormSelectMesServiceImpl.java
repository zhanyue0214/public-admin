package com.ruoyi.h5Jump.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.h5Jump.domain.AppH5LaXinFormSelectMes;
import com.ruoyi.h5Jump.mapper.AppH5LaXinFormSelectMesMapper;
import com.ruoyi.h5Jump.service.IAppH5LaXinFormSelectMesService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 下拉选项内容Service业务层处理
 *
 * @author ruoyi
 * @date 2025-11-09
 */
@Service
public class AppH5LaXinFormSelectMesServiceImpl extends ServiceImpl<AppH5LaXinFormSelectMesMapper, AppH5LaXinFormSelectMes> implements IAppH5LaXinFormSelectMesService {

    /**
     * 查询下拉选项内容
     *
     * @param id 下拉选项内容主键
     * @return 下拉选项内容
     */
    @Override
    public AppH5LaXinFormSelectMes selectAppH5LaXinFormSelectMesById(Long id) {
        return this.getMesById(id);
    }

    /**
     * 查询下拉选项内容列表
     *
     * @param appH5LaXinFormSelectMes 下拉选项内容
     * @return 下拉选项内容
     */
    @Override
    public List<AppH5LaXinFormSelectMes> selectAppH5LaXinFormSelectMesList(AppH5LaXinFormSelectMes appH5LaXinFormSelectMes) {
        return this.getBaseMapper().selectAppH5LaXinFormSelectMesList(appH5LaXinFormSelectMes);
    }

    /**
     * 新增下拉选项内容
     *
     * @param appH5LaXinFormSelectMes 下拉选项内容
     * @return 结果
     */
    @Override
    public boolean insertAppH5LaXinFormSelectMes(AppH5LaXinFormSelectMes appH5LaXinFormSelectMes) {
        return this.save(appH5LaXinFormSelectMes);
    }

    /**
     * 修改下拉选项内容
     *
     * @param appH5LaXinFormSelectMes 下拉选项内容
     * @return 结果
     */
    @Override
    public boolean updateAppH5LaXinFormSelectMes(AppH5LaXinFormSelectMes appH5LaXinFormSelectMes) {
        return this.updateById(appH5LaXinFormSelectMes);
    }

    /**
     * 根据id获取数据
     *
     * @param id 下拉选项内容主键
     * @return 下拉选项内容
     */
    @Override
    public AppH5LaXinFormSelectMes getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        AppH5LaXinFormSelectMes byId = this.getById(id);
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
        LambdaUpdateWrapper<AppH5LaXinFormSelectMes> lamU = new LambdaUpdateWrapper<>();
        lamU.eq(AppH5LaXinFormSelectMes::getId, vio.getId());
        lamU.set(AppH5LaXinFormSelectMes::getStatus, vio.getStatus());
        lamU.setSql("version=version+1");
        return this.update(lamU);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void flushMes(Long h5LaXinFormSelectId, List<String> list) {
        if (ObjectUtils.isEmpty(h5LaXinFormSelectId) || CollectionUtils.isEmpty(list)) {
            throw new RuntimeException("更新下拉框选项失败，参数不完整");
        }
        // 删除旧数据
        this.deleteMesBySelectId(h5LaXinFormSelectId);
        // 保存新数据
        List<AppH5LaXinFormSelectMes> newList = new ArrayList<>();
        for (int i = 0, length = list.size(); i < length; i++) {
            AppH5LaXinFormSelectMes appH5LaXinFormSelectMes = new AppH5LaXinFormSelectMes();
            appH5LaXinFormSelectMes.setSelectId(h5LaXinFormSelectId);
            appH5LaXinFormSelectMes.setName(list.get(i));
            appH5LaXinFormSelectMes.setStatus(AppConst.STATUS_TRUE);
            appH5LaXinFormSelectMes.setSort((long) (length - i));
            newList.add(appH5LaXinFormSelectMes);
        }
        this.saveBatch(newList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteMesBySelectId(Long h5LaXinFormSelectId) {
        if (ObjectUtils.isEmpty(h5LaXinFormSelectId)) {
            throw new RuntimeException("删除下拉框选项失败，参数不完整");
        }
        LambdaUpdateWrapper<AppH5LaXinFormSelectMes> lamU = Wrappers.lambdaUpdate();
        lamU.eq(AppH5LaXinFormSelectMes::getSelectId, h5LaXinFormSelectId);
        this.remove(lamU);
    }

    @Override
    public List<String> getListBySelectId(Long h5LaXinFormSelectId) {
        if (ObjectUtils.isEmpty(h5LaXinFormSelectId)) {
            throw new RuntimeException("获取下拉框选项失败，参数不完整");
        }
        LambdaQueryWrapper<AppH5LaXinFormSelectMes> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppH5LaXinFormSelectMes::getSelectId, h5LaXinFormSelectId);
        lamQ.eq(AppH5LaXinFormSelectMes::getDelFlag, AppConst.IS_DEL_FALSE);
        lamQ.eq(AppH5LaXinFormSelectMes::getStatus, AppConst.STATUS_TRUE);
        lamQ.orderByDesc(AppH5LaXinFormSelectMes::getSort);
        lamQ.orderByDesc(AppH5LaXinFormSelectMes::getCreateTime);
        lamQ.select(AppH5LaXinFormSelectMes::getName);
        List<AppH5LaXinFormSelectMes> list = this.list(lamQ);
        List<String> returnList = new ArrayList<>();
        for (AppH5LaXinFormSelectMes appH5LaXinFormSelectMes : list) {
            returnList.add(appH5LaXinFormSelectMes.getName());
        }
        return returnList;
    }

    @Override
    public List<String> getSelectListByRelId(Long selectId) {
        if (ObjectUtils.isEmpty(selectId)) {
            throw new RuntimeException("获取下拉选项列表失败，参数丢失:" + selectId);
        }
        LambdaQueryWrapper<AppH5LaXinFormSelectMes> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppH5LaXinFormSelectMes::getStatus, AppConst.STATUS_TRUE);
        lamQ.eq(AppH5LaXinFormSelectMes::getSelectId, selectId);
        lamQ.orderByDesc(AppH5LaXinFormSelectMes::getSort);
        lamQ.orderByDesc(AppH5LaXinFormSelectMes::getCreateTime);
        List<AppH5LaXinFormSelectMes> list = this.list(lamQ);
        List<String> labelList = new ArrayList<>();
        for (AppH5LaXinFormSelectMes appH5LaXinFormSelectMes : list) {
            labelList.add(appH5LaXinFormSelectMes.getName());
        }
        return labelList;
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<AppH5LaXinFormSelectMes> getLamQ() {
        LambdaQueryWrapper<AppH5LaXinFormSelectMes> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(AppH5LaXinFormSelectMes::getCreateTime);
        return lamQ;
    }

}
