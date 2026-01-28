package com.ruoyi.h5Jump.service.impl;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.po.app.IdNamePo;
import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.common.core.page.PageDomain;
import com.ruoyi.common.core.page.TableSupport;
import com.ruoyi.h5Jump.domain.AppH5LaXin;
import com.ruoyi.h5Jump.domain.AppH5LaXinFormUserSubmit;
import com.ruoyi.h5Jump.mapper.AppH5LaXinFormUserSubmitMapper;
import com.ruoyi.h5Jump.po.h5LaXinFormUserSubmit.AppH5LaXinFormUserSubmitSingleMesPo;
import com.ruoyi.h5Jump.service.IAppH5LaXinFormService;
import com.ruoyi.h5Jump.service.IAppH5LaXinFormUserSubmitService;
import com.ruoyi.h5Jump.service.IAppH5LaXinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 提交数据Service业务层处理
 *
 * @author ruoyi
 * @date 2025-11-09
 */
@Service
public class AppH5LaXinFormUserSubmitServiceImpl extends ServiceImpl<AppH5LaXinFormUserSubmitMapper, AppH5LaXinFormUserSubmit> implements IAppH5LaXinFormUserSubmitService {

    @Autowired
    private IAppH5LaXinService appH5LaXinService;
    @Autowired
    private IAppH5LaXinFormService appH5LaXinFormService;

    /**
     * 查询提交数据
     *
     * @param id 提交数据主键
     * @return 提交数据
     */
    @Override
    public AppH5LaXinFormUserSubmit selectAppH5LaXinFormUserSubmitById(Long id) {
        return this.getMesById(id);
    }

    /**
     * 查询提交数据列表
     *
     * @param appH5LaXinFormUserSubmit 提交数据
     * @return 提交数据
     */
    @Override
    public IPage<AppH5LaXinFormUserSubmit> selectAppH5LaXinFormUserSubmitList(AppH5LaXinFormUserSubmit appH5LaXinFormUserSubmit) {
        PageDomain pageDomain = TableSupport.buildPageRequest();
        Integer pageNum = pageDomain.getPageNum();
        Integer pageSize = pageDomain.getPageSize();
        LambdaQueryWrapper<AppH5LaXinFormUserSubmit> lamQ = this.getLamQ();
        if (!ObjectUtils.isEmpty(appH5LaXinFormUserSubmit.getLaXinId())) {
            lamQ.eq(AppH5LaXinFormUserSubmit::getLaXinId, appH5LaXinFormUserSubmit.getLaXinId());
        }
        lamQ.orderByDesc(AppH5LaXinFormUserSubmit::getCreateTime);
        Page<AppH5LaXinFormUserSubmit> pageS = new Page<>(pageNum, pageSize);
        IPage<AppH5LaXinFormUserSubmit> page = this.page(pageS, lamQ);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        page.convert(u -> {
            JSONObject jsonObject = new JSONObject();
            String mes = u.getMes();
            jsonObject.put("id", u.getId().toString());
            jsonObject.put("createTime", sdf.format(u.getCreateTime()));
            jsonObject.put("remark", u.getRemark());
            jsonObject.put("mes", mes);
            List<AppH5LaXinFormUserSubmitSingleMesPo> pos = JSONArray.parseArray(mes, AppH5LaXinFormUserSubmitSingleMesPo.class);
            for (AppH5LaXinFormUserSubmitSingleMesPo po : pos) {
                jsonObject.put(po.getId(), po.getValue());
            }
            return jsonObject;
        });
        return page;
    }

    /**
     * 新增提交数据
     *
     * @param appH5LaXinFormUserSubmit 提交数据
     * @return 结果
     */
    @Override
    public boolean insertAppH5LaXinFormUserSubmit(AppH5LaXinFormUserSubmit appH5LaXinFormUserSubmit) {
        return this.save(appH5LaXinFormUserSubmit);
    }

    /**
     * 修改提交数据
     *
     * @param appH5LaXinFormUserSubmit 提交数据
     * @return 结果
     */
    @Override
    public boolean updateAppH5LaXinFormUserSubmit(AppH5LaXinFormUserSubmit appH5LaXinFormUserSubmit) {
        return this.updateById(appH5LaXinFormUserSubmit);
    }

    /**
     * 根据id获取数据
     *
     * @param id 提交数据主键
     * @return 提交数据
     */
    @Override
    public AppH5LaXinFormUserSubmit getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        AppH5LaXinFormUserSubmit byId = this.getById(id);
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
    public boolean saveByUserSubmit(JSONObject jsonObject) {
        // 拉新表id
        Long h5LaXinId = jsonObject.getLong("id");
        jsonObject.remove("id");
        Set<String> keys = jsonObject.keySet();
        if (keys.isEmpty()) {
            throw new RuntimeException("保存失败，保存内容为空");
        }
        AppH5LaXin appH5LaXin = this.appH5LaXinService.getMesById(h5LaXinId);
        Map<String, String> formNameMap = this.appH5LaXinFormService.getNameMapByIdSet(keys);
        List<AppH5LaXinFormUserSubmitSingleMesPo> pos = new ArrayList<>();
        for (String key : keys) {
            AppH5LaXinFormUserSubmitSingleMesPo po = new AppH5LaXinFormUserSubmitSingleMesPo();
            po.setId(key);
            po.setLabel(formNameMap.get(key));
            po.setValue(jsonObject.getString(key));
            pos.add(po);
        }
        AppH5LaXinFormUserSubmit submit = new AppH5LaXinFormUserSubmit();
        submit.setLaXinId(h5LaXinId);
        submit.setRemark(appH5LaXin.getRemark());
        submit.setMes(JSONObject.toJSONString(pos));
        return this.save(submit);
    }

    @Override
    public List<IdNamePo> getLaXinIdNameList() {
        return this.appH5LaXinService.getIdNameList();
    }

    @Override
    public List<IdNamePo> getLaXinFormIdNameList(GetByIdVio vio) {
        return this.appH5LaXinFormService.getIdNameListByLaXinId(vio.getId());
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<AppH5LaXinFormUserSubmit> getLamQ() {
        LambdaQueryWrapper<AppH5LaXinFormUserSubmit> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(AppH5LaXinFormUserSubmit::getCreateTime);
        return lamQ;
    }

}
