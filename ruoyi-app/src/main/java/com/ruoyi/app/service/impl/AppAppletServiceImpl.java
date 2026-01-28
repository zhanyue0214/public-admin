package com.ruoyi.app.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.common.util.AppFileUtil;
import com.ruoyi.app.common.util.PublicUtils;
import com.ruoyi.app.domain.AppApplet;
import com.ruoyi.app.mapper.AppAppletMapper;
import com.ruoyi.app.po.app.LabelValueMapListPo;
import com.ruoyi.app.po.app.LabelValuePo;
import com.ruoyi.app.po.app.applet.AppAppletPo;
import com.ruoyi.app.po.redis.applet.RedisAppAppletAdPo;
import com.ruoyi.app.po.redis.applet.RedisAppAppletPo;
import com.ruoyi.app.po.redis.applet.RedisListAllAppletPo;
import com.ruoyi.app.po.redis.config.AppConfigPo;
import com.ruoyi.app.service.IAppAppletService;
import com.ruoyi.app.service.IAppConfigService;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app.vio.app.openInterface.GetPageMesVio;
import com.ruoyi.app.vio.applet.AppLetAddVio;
import com.ruoyi.app.vio.applet.AppletUpdateVio;
import com.ruoyi.app2.service.IApp2ConfigService;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.app.util.UserUtil;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 小程序管理Service业务层处理
 *
 * @author i
 * @date 2025-09-24
 */
@Service
public class AppAppletServiceImpl extends ServiceImpl<AppAppletMapper, AppApplet> implements IAppAppletService {

    @Autowired
    private RedisCache redisCache;
    @Autowired
    private IAppConfigService appConfigService;
    @Autowired
    private IApp2ConfigService app2ConfigService;

    /**
     * 查询小程序管理
     *
     * @param id 小程序管理主键
     * @return 小程序管理
     */
    @Override
    public AppAppletPo selectAppAppById(Long id) {
        AppAppletPo po = new AppAppletPo();
        AppApplet app = this.getMesById(id);
        BeanUtils.copyProperties(app, po);
        if (!StringUtils.isEmpty(app.getAd5NotTaskCategory())) {
            po.setAd5NotTaskCategoryList(Arrays.asList(app.getAd5NotTaskCategory().split(AppConst.STRING_SPLIT)));
        } else {
            po.setAd5NotTaskCategoryList(new ArrayList<>());
        }
        String backUrlByRedis = this.app2ConfigService.getBackUrlByRedis();
        if (!StringUtils.isEmpty(po.getBackImg())) {
            po.setBackImg(backUrlByRedis + po.getBackImg());
        }
        if (!StringUtils.isEmpty(po.getButtonImg())) {
            po.setButtonImg(backUrlByRedis + po.getButtonImg());
        }
        if (!StringUtils.isEmpty(po.getTaskImg())) {
            po.setTaskImg(backUrlByRedis + po.getTaskImg());
        }
        if (!StringUtils.isEmpty(po.getTaskButtonImg())) {
            po.setTaskButtonImg(backUrlByRedis + po.getTaskButtonImg());
        }
        return po;
    }

    /**
     * 查询小程序管理列表
     *
     * @param appApp 小程序管理
     * @return 小程序管理
     */
    @Override
    public List<AppApplet> selectAppAppList(AppApplet appApp) {
        return this.getBaseMapper().selectAppAppList(appApp);
    }

    /**
     * 新增小程序管理
     *
     * @param vio 小程序管理
     * @return 结果
     */
    @Override
    public boolean insertAppApp(AppLetAddVio vio) {
        AppApplet byAppId = this.getByAppId(vio.getAppId());
        if (!ObjectUtils.isEmpty(byAppId)) {
            throw new RuntimeException("appId已存在，小程序名称：" + byAppId.getName());
        }
        Long id = IdWorker.getId(AppApplet.class);
        AppApplet appApplet = new AppApplet();
        this.checkBySave(appApplet, vio);
        if (!CollectionUtils.isEmpty(vio.getAd5NotTaskCategoryList())) {
            List<String> ad5NotTaskCategoryList = vio.getAd5NotTaskCategoryList();
            appApplet.setAd5NotTaskCategory(StringUtils.join(ad5NotTaskCategoryList, AppConst.STRING_SPLIT));
        }
        appApplet.setId(id);
        appApplet.setDelFlag(AppConst.IS_DEL_FALSE);
        this.editSaveFile(vio, appApplet);
        BeanUtils.copyProperties(vio, appApplet);
        this.checkAdStatus(appApplet);
        return this.save(appApplet);
    }

    /**
     * 修改小程序管理
     *
     * @param vio 小程序管理
     * @return 结果
     */
    @Override
    public boolean updateAppApp(AppletUpdateVio vio) {
        AppApplet appApplet = this.getMesById(vio.getId());
        this.checkBySave(appApplet, vio);
        List<String> oldImgList = this.editSaveFile(vio, appApplet);
        BeanUtils.copyProperties(vio, appApplet);
        this.checkAdStatus(appApplet);
        if (!CollectionUtils.isEmpty(vio.getAd5NotTaskCategoryList())) {
            List<String> ad5NotTaskCategoryList = vio.getAd5NotTaskCategoryList();
            appApplet.setAd5NotTaskCategory(StringUtils.join(ad5NotTaskCategoryList, AppConst.STRING_SPLIT));
        } else {
            appApplet.setAd5NotTaskCategory("");
        }
        boolean b = this.updateById(appApplet);
        if (b) {
            this.delRedis(appApplet.getAppId());
            for (String oldImg : oldImgList) {
                AppFileUtil.delFileAndParentNullFileBySrc(oldImg);
            }
        }
        return b;
    }

    /**
     * 保存文件，并返回旧的文件地址
     *
     * @param vio       变更vio
     * @param appApplet 小程序表
     * @return 旧的文件地址
     */
    private List<String> editSaveFile(AppLetAddVio vio, AppApplet appApplet) {
        List<String> oldFilePath = new ArrayList<>();
        String filePathById = this.getFilePathById(appApplet.getId());
        if (!ObjectUtils.isEmpty(vio.getAppCertPathFile())) {
            if (!StringUtils.isEmpty(appApplet.getAppCertPath())) {
                oldFilePath.add(appApplet.getAppCertPath());
            }
            appApplet.setAppCertPath(AppFileUtil.uploadFile(vio.getAppCertPathFile(), filePathById));
        }
        if (!ObjectUtils.isEmpty(vio.getAlipayCertPathFile())) {
            if (!StringUtils.isEmpty(appApplet.getAlipayCertPath())) {
                oldFilePath.add(appApplet.getAlipayCertPath());
            }
            appApplet.setAlipayCertPath(AppFileUtil.uploadFile(vio.getAlipayCertPathFile(), filePathById));
        }
        if (!ObjectUtils.isEmpty(vio.getAlipayRootCertPathFile())) {
            if (!StringUtils.isEmpty(appApplet.getAlipayRootCertPath())) {
                oldFilePath.add(appApplet.getAlipayRootCertPath());
            }
            appApplet.setAlipayRootCertPath(AppFileUtil.uploadFile(vio.getAlipayRootCertPathFile(), filePathById));
        }
        if (!ObjectUtils.isEmpty(vio.getBackImgFile())) {
            if (!StringUtils.isEmpty(appApplet.getBackImg())) {
                oldFilePath.add(appApplet.getBackImg());
            }
            appApplet.setBackImg(AppFileUtil.uploadFile(vio.getBackImgFile(), filePathById));
        }
        if (!ObjectUtils.isEmpty(vio.getButtonImgFile())) {
            if (!StringUtils.isEmpty(appApplet.getButtonImg())) {
                oldFilePath.add(appApplet.getButtonImg());
            }
            appApplet.setButtonImg(AppFileUtil.uploadFile(vio.getButtonImgFile(), filePathById));
        }
        if (!ObjectUtils.isEmpty(vio.getTaskImgFile())) {
            if (!StringUtils.isEmpty(appApplet.getTaskImg())) {
                oldFilePath.add(appApplet.getTaskImg());
            }
            appApplet.setTaskImg(AppFileUtil.uploadFile(vio.getTaskImgFile(), filePathById));
        }
        if (!ObjectUtils.isEmpty(vio.getTaskButtonImgFile())) {
            if (!StringUtils.isEmpty(appApplet.getTaskButtonImg())) {
                oldFilePath.add(appApplet.getTaskButtonImg());
            }
            appApplet.setTaskButtonImg(AppFileUtil.uploadFile(vio.getTaskButtonImgFile(), filePathById));
        }
        return oldFilePath;
    }

    /**
     * 新增或修改前校验
     */
    private void checkBySave(AppApplet appApplet, AppLetAddVio vio) {
        switch (vio.getEncryption()) {
            case AppConst.ENCRYPTION_1:
                // 密钥
                if (StringUtils.isEmpty(vio.getAlipayPublicKey())) {
                    throw new RuntimeException("支付宝公钥不能为空");
                }
                if (StringUtils.isEmpty(vio.getPrivateKey())) {
                    throw new RuntimeException("应用私钥不能为空");
                }
                if (StringUtils.isEmpty(vio.getPublicKey())) {
                    throw new RuntimeException("应用公钥不能为空");
                }
                break;
            case AppConst.ENCRYPTION_2:
                // 证书
                if (ObjectUtils.isEmpty(vio.getAppCertPathFile()) && StringUtils.isEmpty(appApplet.getAppCertPath())) {
                    throw new RuntimeException("应用公钥不能为空");
                }
                if (ObjectUtils.isEmpty(vio.getAlipayCertPathFile()) && StringUtils.isEmpty(appApplet.getAlipayCertPath())) {
                    throw new RuntimeException("支付宝公钥不能为空");
                }
                if (ObjectUtils.isEmpty(vio.getAlipayRootCertPathFile()) && StringUtils.isEmpty(appApplet.getAlipayRootCertPath())) {
                    throw new RuntimeException("支付宝根证书不能为空");
                }
                break;
            default:
                throw new RuntimeException("加密方式有误：" + vio.getEncryption());
        }
        Long designatedPayment = vio.getDesignatedPayment();
        if (!ObjectUtils.isEmpty(designatedPayment)) {
            AppApplet mesById = this.getMesById(designatedPayment);
            if (!AppConst.ENCRYPTION_2.equals(mesById.getEncryption())) {
                throw new RuntimeException("指定打款小程序加密方式需要为证书加密");
            }
        }
    }

    /**
     * 根据id获取数据
     *
     * @param id 小程序管理主键
     * @return 小程序管理
     */
    @Override
    public AppApplet getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        AppApplet byId = this.getById(id);
        if (ObjectUtils.isEmpty(byId)) {
            throw new RuntimeException("未找到对应数据");
        }
        return byId;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteByIds(Long[] ids) {
        LambdaQueryWrapper<AppApplet> lamQ = Wrappers.lambdaQuery();
        lamQ.in(AppApplet::getDesignatedPayment, Arrays.asList(ids));
        lamQ.in(AppApplet::getDelFlag, AppConst.IS_DEL_FALSE);
        List<AppApplet> list = this.list(lamQ);
        if (!CollectionUtils.isEmpty(list)) {
            AppApplet appApplet = list.get(0);
            throw new RuntimeException("删除失败，应用：“" + appApplet.getName() + "”使用了删除的小程序作为支付对象");
        }
        boolean b = this.removeBatchByIds(Arrays.asList(ids));
        if (b) {
            for (Long id : ids) {
                this.delRedis(String.valueOf(id));
            }
        }
        return b;
    }

    @Override
    public boolean updateStatus(UpdateStatusVio vio) {
        AppApplet mesById = this.getMesById(vio.getId());
        String status = vio.getStatus();
        LambdaUpdateWrapper<AppApplet> lamU = new LambdaUpdateWrapper<>();
        lamU.eq(AppApplet::getId, vio.getId());
        switch (vio.getType()) {
            case AppConst.AD_TYPE_1:
                mesById.setAd1Status(status);
                lamU.set(AppApplet::getAd1Status, vio.getStatus());
                break;
            case AppConst.AD_TYPE_2:
                mesById.setAd2Status(status);
                break;
            case AppConst.AD_TYPE_3:
                mesById.setAd3Status(status);
                break;
            case AppConst.AD_TYPE_4:
                mesById.setAd4Status(status);
                break;
            case AppConst.AD_TYPE_5:
                mesById.setAd5Status(status);
                break;
            case AppConst.AD_TYPE_6:
                mesById.setAd6Status(status);
                break;
            default:
                mesById.setStatus(status);
                break;
        }
        this.checkAdStatus(mesById);
        boolean b = this.updateById(mesById);
        this.delRedis(mesById.getAppId());
        return b;
    }

    @Override
    public AppApplet getByAppId(String appId) {
        LambdaQueryWrapper<AppApplet> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppApplet::getAppId, appId);
        List<AppApplet> list = this.list(lamQ);
        if (CollectionUtils.isEmpty(list)) {
            return null;
        }
        return list.get(0);
    }

    @Override
    public AppApplet getByAppIdNotNull(String appId) {
        AppApplet appApplet = this.getByAppId(appId);
        if (ObjectUtils.isEmpty(appApplet)) {
            throw new RuntimeException("未找到对应小程序");
        }
        return appApplet;
    }

    @Override
    public AppApplet getByAppIdAndCheckStatus(String appId) {
        AppApplet byAppId = this.getByAppId(appId);
        if (ObjectUtils.isEmpty(byAppId)) {
            throw new RuntimeException("当前小程序不存在");
        }
        if (!AppConst.STATUS_TRUE.equals(byAppId.getStatus())) {
            throw new RuntimeException("当前小程序已停用");
        }
        return byAppId;
    }

    @Override
    public void delRedis(String appId) {
        redisCache.deleteObject(AppConst.REDIS_LIST_APPLET);
        redisCache.deleteObject(this.getRedisKeyByAppId(appId));
    }

//    @Override
//    public void initRedisAppApplet(AppApplet appApplet) {
//        if (ObjectUtils.isEmpty(appApplet)) {
//            return;
//        }
//        String key = this.getRedisKeyByAppId(appApplet.getAppId());
//        RedisAppAppletPo po = new RedisAppAppletPo();
//        po.setAdMes(this.initRedisAppAppletAdPoByTb(appApplet));
//        if (!ObjectUtils.isEmpty(po)) {
//            // 有效期1天
//            redisCache.setCacheObject(key, po, 1, TimeUnit.DAYS);
//        }
//    }

    @Override
    public RedisAppAppletPo getByRedis(GetPageMesVio vio) {
        String key = this.getRedisKeyByAppId(vio.getAppId());
        RedisAppAppletPo po = redisCache.getCacheObject(key);
        if (ObjectUtils.isEmpty(po)) {
            AppApplet appApplet = this.getByAppIdAndCheckStatus(vio.getAppId());
            po = new RedisAppAppletPo();
            po.setAdMes(this.initRedisAppAppletAdPoByTb(appApplet));
            String modelType = appApplet.getModelType();
            if (StringUtils.isEmpty(modelType)) {
                modelType = AppConst.APPLET_MODEL_TYPE_1;
            }
            po.setModelType(modelType);
            if (AppConst.STATUS_TRUE.equals(appApplet.getPersonalizationStatus())) {
                // 个性化内容
                String backUrlByRedis = this.app2ConfigService.getBackUrlByRedis();
                if (!StringUtils.isEmpty(appApplet.getBackImg())) {
                    po.setBackImg(backUrlByRedis + appApplet.getBackImg());
                }
                if (!StringUtils.isEmpty(appApplet.getButtonImg())) {
                    po.setButtonImg(backUrlByRedis + appApplet.getButtonImg());
                }
                if (!StringUtils.isEmpty(appApplet.getTaskImg())) {
                    po.setTaskImg(backUrlByRedis + appApplet.getTaskImg());
                }
                if (!StringUtils.isEmpty(appApplet.getTaskButtonImg())) {
                    po.setTaskButtonImg(backUrlByRedis + appApplet.getTaskButtonImg());
                }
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
    public List<RedisListAllAppletPo> listAllByRedis() {
        List<RedisListAllAppletPo> pos = redisCache.getCacheObject(AppConst.REDIS_LIST_APPLET);
        if (null != pos) {
            return pos;
        }
        LambdaQueryWrapper<AppApplet> lamQ = Wrappers.lambdaQuery();
        lamQ.eq(AppApplet::getDelFlag, AppConst.IS_DEL_FALSE);
        lamQ.orderByDesc(AppApplet::getCreateTime);
        lamQ.select(AppApplet::getId, AppApplet::getAppId, AppApplet::getName);
        List<AppApplet> list = this.list(lamQ);
        if (CollectionUtils.isEmpty(list)) {
            return new ArrayList<>();
        }
        pos = JSONArray.parseArray(JSONArray.toJSONString(list), RedisListAllAppletPo.class);
        redisCache.setCacheObject(AppConst.REDIS_LIST_APPLET, pos);
        return pos;
    }

    @Override
    public List<LabelValuePo> listAllCertificate() {
        LambdaQueryWrapper<AppApplet> lamQ = this.getLamQ();
        lamQ.eq(AppApplet::getEncryption, AppConst.ENCRYPTION_2);
        lamQ.select(AppApplet::getId, AppApplet::getName, AppApplet::getAppId);
        List<AppApplet> list = this.list(lamQ);
        List<LabelValuePo> pos = new ArrayList<>();
        for (AppApplet appApplet : list) {
            pos.add(new LabelValuePo(appApplet.getName() + "（" + appApplet.getAppId() + "）", String.valueOf(appApplet.getId())));
        }
        return pos;
    }

    @Override
    public AppApplet getLoginApplet() {
        String appId = UserUtil.appGetLoginUser().getAppUser().getAppId();
        AppApplet appApplet = this.getByAppId(appId);
        if (ObjectUtils.isEmpty(appApplet)) {
            throw new RuntimeException("获取当前登录小程序配置信息失败");
        }
        return appApplet;
    }

    @Override
    public LabelValueMapListPo getAppletModelMes() {
        return PublicUtils.getAppletModelMes();
    }

    @Override
    public AppApplet getByConfigDefaultPayment() {
        try {
            AppConfigPo configPo = this.appConfigService.getByRedis();
            AppApplet appApplet = this.getById(configPo.getAlipayFundTransUniTransferAppletId());
            if (!ObjectUtils.isEmpty(appApplet)) {
                return appApplet;
            } else {
                throw new RuntimeException("请联系管理员配置支付小程序");
            }
        } catch (Exception e) {
            throw new RuntimeException("请联系管理员配置支付小程序");
        }
    }

    /**
     * 根据appId获取文件存储路径
     *
     * @param appId appId
     * @return 文件存储路径
     */
    private String getFilePathById(Long appId) {
        if (ObjectUtils.isEmpty(appId)) {
            throw new RuntimeException("获取文件路径失败，appId为空");
        }
        return AppConst.FILE_SAVE_APP_APPLET + AppConst.FILE_SAVE_SPLIT + appId;
    }

    private String getRedisKeyByAppId(String appId) {
        if (StringUtils.isEmpty(appId)) {
            throw new RuntimeException("appId不能为空");
        }
        return AppConst.REDIS_TB_APPLET + appId;
    }

    private RedisAppAppletAdPo initRedisAppAppletAdPoByTb(AppApplet appApplet) {
        RedisAppAppletAdPo ad1 = new RedisAppAppletAdPo();
        if (!ObjectUtils.isEmpty(appApplet)) {
            BeanUtils.copyProperties(appApplet, ad1);
            if (AppConst.STATUS_FALSE.equals(appApplet.getAd1Status())) {
                ad1.setAd1SpaceCode(null);
            }
            if (AppConst.STATUS_FALSE.equals(appApplet.getAd2Status())) {
                ad1.setAd2SpaceCode(null);
            }
            if (AppConst.STATUS_FALSE.equals(appApplet.getAd3Status())) {
                ad1.setAd3SpaceCode(null);
            }
            if (AppConst.STATUS_FALSE.equals(appApplet.getAd4Status())) {
                ad1.setAd4SpaceCode(null);
            }
            if (AppConst.STATUS_FALSE.equals(appApplet.getAd5Status())) {
                ad1.setAd5SpaceCode(null);
                ad1.setAd5NotTaskCategoryList(new ArrayList<>());
            } else {
                String ad5NotTaskCategory = appApplet.getAd5NotTaskCategory();
                if (StringUtils.isEmpty(ad5NotTaskCategory)) {
                    ad1.setAd5NotTaskCategoryList(new ArrayList<>());
                } else {
                    ad1.setAd5NotTaskCategoryList(Arrays.asList(appApplet.getAd5NotTaskCategory().split(AppConst.STRING_SPLIT)));
                }
            }
            if (AppConst.STATUS_FALSE.equals(appApplet.getAd6Status())) {
                ad1.setAd6SpaceCode(null);
            }
        }
        return ad1;
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<AppApplet> getLamQ() {
        LambdaQueryWrapper<AppApplet> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(AppApplet::getCreateTime);
        return lamQ;
    }

    /**
     * 校验广告开启的时候对应的广告id不能为空
     *
     * @param appApplet 核对对象
     */
    private void checkAdStatus(AppApplet appApplet) {
        if (ObjectUtils.isEmpty(appApplet)) {
            return;
        }
        if (AppConst.STATUS_TRUE.equals(appApplet.getAd1Status()) && StringUtils.isEmpty(appApplet.getAd1SpaceCode())) {
            throw new RuntimeException("请先填写图文广告位ID");
        }
        if (AppConst.STATUS_TRUE.equals(appApplet.getAd2Status()) && StringUtils.isEmpty(appApplet.getAd2SpaceCode())) {
            throw new RuntimeException("请先填写信息流广告位ID");
        }
        if (AppConst.STATUS_TRUE.equals(appApplet.getAd3Status()) && StringUtils.isEmpty(appApplet.getAd3SpaceCode())) {
            throw new RuntimeException("请先填写全屏广告位ID");
        }
        if (AppConst.STATUS_TRUE.equals(appApplet.getAd4Status()) && StringUtils.isEmpty(appApplet.getAd4SpaceCode())) {
            throw new RuntimeException("请先填写激励广告位ID");
        }
        if (AppConst.STATUS_TRUE.equals(appApplet.getAd5Status()) && StringUtils.isEmpty(appApplet.getAd5SpaceCode())) {
            throw new RuntimeException("请先填写任务广告位ID");
        }
        if (AppConst.STATUS_TRUE.equals(appApplet.getAd6Status()) && StringUtils.isEmpty(appApplet.getAd6SpaceCode())) {
            throw new RuntimeException("请先填写插屏广告位ID");
        }

    }

}
