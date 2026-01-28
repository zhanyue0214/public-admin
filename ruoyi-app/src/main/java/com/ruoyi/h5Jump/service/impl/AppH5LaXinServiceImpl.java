package com.ruoyi.h5Jump.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.common.util.AppFileUtil;
import com.ruoyi.app.common.util.PublicUtils;
import com.ruoyi.app.po.app.IdNamePo;
import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.po.app.LabelValuePo;
import com.ruoyi.app.service.IAppConfigService;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.h5Jump.domain.AppH5LaXin;
import com.ruoyi.h5Jump.mapper.AppH5LaXinMapper;
import com.ruoyi.h5Jump.po.h5LaXin.AppH5LaXinPo;
import com.ruoyi.h5Jump.po.openInterface.App3GetPageMesByRedisPo;
import com.ruoyi.h5Jump.service.IAppH5LaXinFormSelectService;
import com.ruoyi.h5Jump.service.IAppH5LaXinFormService;
import com.ruoyi.h5Jump.service.IAppH5LaXinService;
import com.ruoyi.h5Jump.vio.h5LaXin.AppH5LaXinAddFormInputVio;
import com.ruoyi.h5Jump.vio.h5LaXin.AppH5LaXinAddVio;
import com.ruoyi.h5Jump.vio.h5LaXin.AppH5LaXinEditVio;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * H5落地页Service业务层处理
 *
 * @author ruoyi
 * @date 2025-11-09
 */
@Service
public class AppH5LaXinServiceImpl extends ServiceImpl<AppH5LaXinMapper, AppH5LaXin> implements IAppH5LaXinService {

    @Autowired
    private RedisCache redisCache;
    @Autowired
    private IAppH5LaXinFormService appH5LaXinFormService;
    @Autowired
    private IAppH5LaXinFormSelectService appH5LaXinFormSelectService;
    @Autowired
    private IAppConfigService appConfigService;
    private String url;

    /**
     * 查询H5落地页
     *
     * @param id H5落地页主键
     * @return H5落地页
     */
    @Override
    public AppH5LaXinPo selectAppH5LaXinById(Long id) {
        AppH5LaXin app = this.getMesById(id);
        AppH5LaXinPo po = new AppH5LaXinPo();
        BeanUtils.copyProperties(app, po);
        if (!StringUtils.isEmpty(po.getBackImg())) {
            po.setBackImg(this.appConfigService.getBackUrlByRedis() + po.getBackImg());
        }
        po.setFormInputList(this.appH5LaXinFormService.getFormInputListByLaXinId(id));
        return po;
    }

    /**
     * 查询H5落地页列表
     *
     * @param appH5LaXin H5落地页
     * @return H5落地页
     */
    @Override
    public List<AppH5LaXin> selectAppH5LaXinList(AppH5LaXin appH5LaXin) {
        return this.getBaseMapper().selectAppH5LaXinList(appH5LaXin);
    }

    /**
     * 新增H5落地页
     *
     * @param vio H5落地页
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean insertAppH5LaXin(AppH5LaXinAddVio vio) {
        // 保存表单内容
        Long id = IdWorker.getId(AppH5LaXin.class);
        this.checkUrl(id, vio.getUrl());
        // 保存表单内容
        List<AppH5LaXinAddFormInputVio> formInputList = JSONArray.parseArray(vio.getFormInputListJson(), AppH5LaXinAddFormInputVio.class);
        this.appH5LaXinFormService.flushMeshMes(id, formInputList);
        // 保存图片
        String fileName = AppFileUtil.uploadFile(vio.getBackImgFile(), AppConst.FILE_SAVE_APP3_LA_XIN);
        AppH5LaXin appH5LaXin = new AppH5LaXin();
        BeanUtils.copyProperties(vio, appH5LaXin);
        appH5LaXin.setId(id);
        appH5LaXin.setBackImg(fileName);
        if (StringUtils.isEmpty(vio.getJumpH5())) {
            // 不跳转
            appH5LaXin.setJumpType(AppConst.JUMP_TYPE_0);
        } else {
            // 跳转h5
            appH5LaXin.setJumpType(AppConst.JUMP_TYPE_1);
        }
        return this.save(appH5LaXin);
    }

    /**
     * 修改H5落地页
     *
     * @param vio H5落地页
     * @return 结果
     */
    @Override
    public boolean updateAppH5LaXin(AppH5LaXinEditVio vio) {
        Long id = vio.getId();
        this.checkUrl(id, vio.getUrl());
        // 保存表单内容
        List<AppH5LaXinAddFormInputVio> formInputList = JSONArray.parseArray(vio.getFormInputListJson(), AppH5LaXinAddFormInputVio.class);
        this.appH5LaXinFormService.flushMeshMes(id, formInputList);
        // 保存图片
        AppH5LaXin appH5LaXin = this.getMesById(id);
        String oldImg = appH5LaXin.getBackImg();
        BeanUtils.copyProperties(vio, appH5LaXin);
        if (!ObjectUtils.isEmpty(vio.getBackImgFile())) {
            oldImg = appH5LaXin.getBackImg();
            appH5LaXin.setBackImg(AppFileUtil.uploadFile(vio.getBackImgFile(), AppConst.FILE_SAVE_APP3_LA_XIN));
        }
        if (StringUtils.isEmpty(vio.getJumpH5())) {
            // 不跳转
            appH5LaXin.setJumpType(AppConst.JUMP_TYPE_0);
        } else {
            // 跳转h5
            appH5LaXin.setJumpType(AppConst.JUMP_TYPE_1);
        }
        boolean b = this.updateById(appH5LaXin);
        if (b && !StringUtils.isEmpty(oldImg) && !ObjectUtils.isEmpty(vio.getBackImgFile())) {
            AppFileUtil.delFileAndParentNullFileBySrc(oldImg);
        }
        this.delRedis(appH5LaXin.getUrl());
        return b;
    }

    /**
     * 根据id获取数据
     *
     * @param id H5落地页主键
     * @return H5落地页
     */
    @Override
    public AppH5LaXin getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        AppH5LaXin byId = this.getById(id);
        if (ObjectUtils.isEmpty(byId)) {
            throw new RuntimeException("未找到对应数据");
        }
        return byId;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteByIds(Long[] ids) {
        LambdaQueryWrapper<AppH5LaXin> lamQ = Wrappers.lambdaQuery();
        lamQ.in(AppH5LaXin::getId, Arrays.asList(ids));
        List<AppH5LaXin> list = this.list(lamQ);
        if (!CollectionUtils.isEmpty(list)) {
            for (AppH5LaXin appH5LaXin : list) {
                appH5LaXin.setDelFlag(AppConst.IS_DEL_TRUE);
                this.delRedis(appH5LaXin.getUrl());
            }
            this.updateBatchById(list);
        }
        return true;
    }

    @Override
    public boolean updateStatus(UpdateStatusVio vio) {
        AppH5LaXin mesById = this.getMesById(vio.getId());
        mesById.setStatus(vio.getStatus());
        boolean b = this.updateById(mesById);
        if (b) {
            this.delRedis(mesById.getUrl());
        }
        return b;
    }

    @Override
    public LabelValueMapListPo getInputType() {
        return PublicUtils.getH5LaXinInputTypeMes();
    }

    @Override
    public List<LabelValuePo> getSelectList() {
        return this.appH5LaXinFormSelectService.getSelectList();
    }

    @Override
    public App3GetPageMesByRedisPo getRedisByUrl(String url) {
        String key = this.getRedisKeyByUrl(url);
        App3GetPageMesByRedisPo po = redisCache.getCacheObject(key);
        if (ObjectUtils.isEmpty(po)) {
            AppH5LaXin appH5LaXin = this.getAndCheckStatusByUrl(url);
            po = new App3GetPageMesByRedisPo();
            BeanUtils.copyProperties(appH5LaXin, po);
            if (!StringUtils.isEmpty(po.getBackImg())) {
                po.setBackImg(this.appConfigService.getBackUrlByRedis() + po.getBackImg());
            }
            if (StringUtils.isEmpty(po.getButtonText())) {
                po.setButtonText("立即申请");
            }
            // 有效期1天
            redisCache.setCacheObject(key, po, 1, TimeUnit.DAYS);
        } else {
            // 1天内有人访问就续期
            redisCache.expire(key, 1, TimeUnit.DAYS);
        }
        return po;
    }

    @Override
    public void delRedis(String url) {
        redisCache.deleteObject(this.getRedisKeyByUrl(url));
    }

    @Override
    public AppH5LaXin getAndCheckStatusByUrl(String url) {
        this.url = url;
        if (StringUtils.isEmpty(url)) {
            throw new RuntimeException("参数不完整");
        }
        LambdaQueryWrapper<AppH5LaXin> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppH5LaXin::getUrl, url);
        List<AppH5LaXin> list = this.list(lamQ);
        if (CollectionUtils.isEmpty(list)) {
            throw new RuntimeException("未找到对应数据:" + url);
        }
        AppH5LaXin appH5LaXin = list.get(0);
        if (!AppConst.STATUS_TRUE.equals(appH5LaXin.getStatus())) {
            throw new RuntimeException("当前地址状态有误，请联系后台。:" + url);
        }
        return appH5LaXin;
    }

    @Override
    public List<IdNamePo> getIdNameList() {
        LambdaQueryWrapper<AppH5LaXin> lamQ = this.getLamQ();
        lamQ.select(AppH5LaXin::getId, AppH5LaXin::getUrl);
        List<AppH5LaXin> list = this.list(lamQ);
        return list.stream().map(appH5LaXin -> {
            IdNamePo po = new IdNamePo();
            po.setId(appH5LaXin.getId());
            po.setName(appH5LaXin.getUrl());
            return po;
        }).collect(Collectors.toList());
    }

    private String getRedisKeyByUrl(String url) {
        if (StringUtils.isEmpty(url)) {
            throw new RuntimeException("标识不能为空");
        }
        return AppConst.REDIS_TB_H5_LA_XIN + url;
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<AppH5LaXin> getLamQ() {
        LambdaQueryWrapper<AppH5LaXin> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(AppH5LaXin::getSort);
        lamQ.orderByDesc(AppH5LaXin::getCreateTime);
        return lamQ;
    }

    private void checkUrl(Long id, String url) {
        if (ObjectUtils.isEmpty(id) || StringUtils.isEmpty(url)) {
            throw new RuntimeException("参数不完整");
        }
        LambdaQueryWrapper<AppH5LaXin> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppH5LaXin::getDelFlag, AppConst.IS_DEL_FALSE);
        lamQ.eq(AppH5LaXin::getUrl, url);
        lamQ.ne(AppH5LaXin::getId, id);
        if (this.count(lamQ) > 0) {
            throw new RuntimeException("当前url已被使用");
        }
    }

}
