package com.ruoyi.h5Jump.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.po.app.LabelValuePo;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.h5Jump.domain.AppH5LaXinFormSelect;
import com.ruoyi.h5Jump.mapper.AppH5LaXinFormSelectMapper;
import com.ruoyi.h5Jump.po.h5LaXinForm.AppH5LaXinFormGetUseRelIdListPo;
import com.ruoyi.h5Jump.po.h5LaXinFormSelect.AppH5LaXinFormSelectPo;
import com.ruoyi.h5Jump.service.IAppH5LaXinFormSelectMesService;
import com.ruoyi.h5Jump.service.IAppH5LaXinFormSelectService;
import com.ruoyi.h5Jump.service.IAppH5LaXinFormService;
import com.ruoyi.h5Jump.vio.h5LaXinFormSelect.AppH5LaXinFormSelectAddVio;
import com.ruoyi.h5Jump.vio.h5LaXinFormSelect.AppH5LaXinFormSelectEditVio;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 下拉选项Service业务层处理
 *
 * @author ruoyi
 * @date 2025-11-09
 */
@Service
public class AppH5LaXinFormSelectServiceImpl extends ServiceImpl<AppH5LaXinFormSelectMapper, AppH5LaXinFormSelect> implements IAppH5LaXinFormSelectService {

    @Autowired
    private IAppH5LaXinFormSelectMesService appH5LaXinFormSelectMesService;
    @Lazy
    @Autowired
    private IAppH5LaXinFormService appH5LaXinFormService;

    /**
     * 查询下拉选项
     *
     * @param id 下拉选项主键
     * @return 下拉选项
     */
    @Override
    public AppH5LaXinFormSelectPo selectAppH5LaXinFormSelectById(Long id) {
        AppH5LaXinFormSelect appH5LaXinFormSelect = this.getMesById(id);
        AppH5LaXinFormSelectPo po = new AppH5LaXinFormSelectPo();
        BeanUtils.copyProperties(appH5LaXinFormSelect, po);
        po.setList(this.appH5LaXinFormSelectMesService.getListBySelectId(id));
        return po;
    }

    /**
     * 查询下拉选项列表
     *
     * @param appH5LaXinFormSelect 下拉选项
     * @return 下拉选项
     */
    @Override
    public List<AppH5LaXinFormSelect> selectAppH5LaXinFormSelectList(AppH5LaXinFormSelect appH5LaXinFormSelect) {
        return this.getBaseMapper().selectAppH5LaXinFormSelectList(appH5LaXinFormSelect);
    }

    /**
     * 新增下拉选项
     *
     * @param vio 下拉选项
     * @return 结果
     */
    @Override
    public boolean insertAppH5LaXinFormSelect(AppH5LaXinFormSelectAddVio vio) {
        Long id = IdWorker.getId(AppH5LaXinFormSelect.class);
        AppH5LaXinFormSelect app = new AppH5LaXinFormSelect();
        // 更新选项值
        this.appH5LaXinFormSelectMesService.flushMes(id, vio.getList());
        // 保存选项
        BeanUtils.copyProperties(vio, app);
        app.setId(id);
        return this.save(app);
    }

    /**
     * 修改下拉选项
     *
     * @param vio 下拉选项
     * @return 结果
     */
    @Override
    public boolean updateAppH5LaXinFormSelect(AppH5LaXinFormSelectEditVio vio) {
        AppH5LaXinFormSelect app = this.getMesById(vio.getId());
        // 更新选项值
        this.appH5LaXinFormSelectMesService.flushMes(vio.getId(), vio.getList());
        // 保存选项
        BeanUtils.copyProperties(vio, app);
        boolean b = this.updateById(app);
        // 更新redis缓存
        List<AppH5LaXinFormGetUseRelIdListPo> useRelIdList = this.appH5LaXinFormService.getUseByRelId(vio.getId());
        for (AppH5LaXinFormGetUseRelIdListPo appH5LaXinFormGetUseRelIdListPo : useRelIdList) {
            this.appH5LaXinFormService.delRedis(appH5LaXinFormGetUseRelIdListPo.getLaXinId());
        }
        return b;
    }

    /**
     * 根据id获取数据
     *
     * @param id 下拉选项主键
     * @return 下拉选项
     */
    @Override
    public AppH5LaXinFormSelect getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        AppH5LaXinFormSelect byId = this.getById(id);
        if (ObjectUtils.isEmpty(byId)) {
            throw new RuntimeException("未找到对应数据");
        }
        return byId;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteByIds(Long[] ids) {
        List<AppH5LaXinFormGetUseRelIdListPo> useRelIdList = this.appH5LaXinFormService.getUseByRelIdList(ids);
        if (!CollectionUtils.isEmpty(useRelIdList)) {
            String laXinUrlStr = useRelIdList.stream()
                    .map(AppH5LaXinFormGetUseRelIdListPo::getLaXinUrl)
                    .collect(Collectors.joining(","));
            throw new RuntimeException("删除失败,该下拉框还有一下表单使用:" + laXinUrlStr);
        }
        boolean b = this.removeBatchByIds(Arrays.asList(ids));
        if (b) {
            for (Long id : ids) {
                this.appH5LaXinFormSelectMesService.deleteMesBySelectId(id);
            }
        }
        return b;
    }

    @Override
    public boolean updateStatus(UpdateStatusVio vio) {
        LambdaUpdateWrapper<AppH5LaXinFormSelect> lamU = new LambdaUpdateWrapper<>();
        lamU.eq(AppH5LaXinFormSelect::getId, vio.getId());
        lamU.set(AppH5LaXinFormSelect::getStatus, vio.getStatus());
        lamU.setSql("version=version+1");
        return this.update(lamU);
    }

    @Override
    public List<LabelValuePo> getSelectList() {
        LambdaQueryWrapper<AppH5LaXinFormSelect> lamQ = Wrappers.lambdaQuery();
        lamQ.select(AppH5LaXinFormSelect::getId, AppH5LaXinFormSelect::getName);
        lamQ.eq(AppH5LaXinFormSelect::getStatus, AppConst.STATUS_TRUE);
        lamQ.orderByDesc(AppH5LaXinFormSelect::getSort);
        lamQ.orderByDesc(AppH5LaXinFormSelect::getCreateTime);
        List<AppH5LaXinFormSelect> list = this.list(lamQ);
        List<LabelValuePo> pos = new ArrayList<>();
        for (AppH5LaXinFormSelect appH5LaXinFormSelect : list) {
            pos.add(new LabelValuePo(appH5LaXinFormSelect.getName(), appH5LaXinFormSelect.getId().toString()));
        }
        return pos;
    }

    @Override
    public List<String> getSelectListByRelId(Long selectId) {
        if (ObjectUtils.isEmpty(selectId)) {
            throw new RuntimeException("获取下拉选项列表失败，参数丢失:" + selectId);
        }
        return this.appH5LaXinFormSelectMesService.getSelectListByRelId(selectId);
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<AppH5LaXinFormSelect> getLamQ() {
        LambdaQueryWrapper<AppH5LaXinFormSelect> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(AppH5LaXinFormSelect::getCreateTime);
        return lamQ;
    }

}
