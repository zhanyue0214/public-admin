package com.ruoyi.app2.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.common.util.AppFileUtil;
import com.ruoyi.app.common.util.PublicUtils;
import com.ruoyi.app.vio.app2.config.App2ConfigUpdateVio;
import com.ruoyi.app2.domain.App2Config;
import com.ruoyi.app2.mapper.App2ConfigMapper;
import com.ruoyi.app2.po.config.App2ConfigIndexPo;
import com.ruoyi.app2.po.config.App2ConfigPo;
import com.ruoyi.app2.service.IApp2ConfigService;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * 小程序2基础配置Service业务层处理
 *
 * @author ruoyi
 * @date 2025-10-22
 */
@Service
public class App2ConfigServiceImpl extends ServiceImpl<App2ConfigMapper, App2Config> implements IApp2ConfigService {

    @Autowired
    private RedisCache redisCache;

    /**
     * 查询基础配置
     *
     * @return 基础配置
     */
    @Override
    public App2Config getTb() {
        LambdaQueryWrapper<App2Config> lamQ = new LambdaQueryWrapper<>();
        lamQ.orderByDesc(App2Config::getCreateTime);
        List<App2Config> list = this.list(lamQ);
        App2Config config;
        if (CollectionUtils.isEmpty(list)) {
            config = new App2Config();
        } else {
            config = list.get(0);
        }
        return config;
    }

    @Override
    public App2Config getTbAndSetBackUrl() {
        App2Config tb = this.getTb();
        String backUrl = tb.getBackUrl();
        if (!StringUtils.isEmpty(backUrl)) {
            if (!StringUtils.isEmpty(tb.getBackImg())) {
                tb.setBackImg(backUrl + tb.getBackImg());
            }
            if (!StringUtils.isEmpty(tb.getButtonImg())) {
                tb.setButtonImg(backUrl + tb.getButtonImg());
            }
            if (!StringUtils.isEmpty(tb.getTaskImg())) {
                tb.setTaskImg(backUrl + tb.getTaskImg());
            }
            if (!StringUtils.isEmpty(tb.getTaskButtonImg())) {
                tb.setTaskButtonImg(backUrl + tb.getTaskButtonImg());
            }
        }
        return tb;
    }

    @Override
    public App2ConfigPo getByRedis() {
        App2ConfigPo po = redisCache.getCacheObject(AppConst.APP2_REDIS_TB_CONFIG);
        if (ObjectUtils.isEmpty(po)) {
            App2Config tb = this.getTb();
            po = this.flushRedis(tb);
        }
        return po;
    }

    @Override
    public App2ConfigIndexPo getAppIndexByRedis() {
        App2ConfigPo configPo = this.getByRedis();
        App2ConfigIndexPo po = new App2ConfigIndexPo();
        if (!ObjectUtils.isEmpty(configPo)) {
            String backUrl = configPo.getBackUrl();
            if (!StringUtils.isEmpty(backUrl)) {
                po.setBackImg(backUrl + configPo.getBackImg());
                po.setButtonImg(backUrl + configPo.getButtonImg());
                po.setTaskImg(backUrl + configPo.getTaskImg());
                po.setTaskButtonImg(backUrl + configPo.getTaskButtonImg());
            }
            List<Integer> showAdIndexList = new ArrayList<>();
            if (!StringUtils.isEmpty(configPo.getShowAdIndex())) {
                try {
                    String[] split = configPo.getShowAdIndex().split(AppConst.STRING_SPLIT);
                    for (String s : split) {
                        showAdIndexList.add(Integer.parseInt(s));
                    }
                } catch (Exception ignored) {
                }
            }
            po.setShowAdIndexList(showAdIndexList);
            String withdrawalInstructions = configPo.getWithdrawalInstructions();
            if (!StringUtils.isEmpty(withdrawalInstructions)) {
                String[] split = withdrawalInstructions.split("\\r\\n");
                po.setWithdrawalInstructions(Arrays.asList(split));
            } else {
                po.setWithdrawalInstructions(new ArrayList<>());
            }
        }
        return po;
    }

    @Override
    public App2ConfigPo flushRedis(App2Config config) {
        if (!ObjectUtils.isEmpty(config)) {
            App2ConfigPo configPo = new App2ConfigPo();
            BeanUtils.copyProperties(config, configPo);
            redisCache.setCacheObject(AppConst.APP2_REDIS_TB_CONFIG, configPo);
            return configPo;
        }
        return null;
    }

    /**
     * 修改基础配置
     *
     * @param vio 基础配置
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateAppConfig(App2ConfigUpdateVio vio) {
        // 删除旧数据
        List<App2Config> list = this.list(Wrappers.lambdaQuery());
        App2Config oldConfig;
        if (!CollectionUtils.isEmpty(list)) {
            oldConfig = list.get(0);
            this.removeBatchByIds(list);
        } else {
            oldConfig = new App2Config();
        }
        if (!StringUtils.isEmpty(vio.getShowAdIndex())) {
            String[] split = vio.getShowAdIndex().split(AppConst.STRING_SPLIT);
            List<Integer> showAdIndexList = new ArrayList<>();
            for (String s : split) {
                if (!StringUtils.isEmpty(s)) {
                    try {
                        showAdIndexList.add(Integer.parseInt(s));
                    } catch (Exception ignored) {
                        throw new RuntimeException("任务完成弹窗内容有误");
                    }
                }
            }
            // 升序
            Collections.sort(showAdIndexList);
            vio.setShowAdIndex(String.join(AppConst.STRING_SPLIT, showAdIndexList.stream().map(String::valueOf).toArray(String[]::new)));
        }
        // 保存新数据
        App2Config config = new App2Config();
        BeanUtils.copyProperties(vio, config);
        config.setBackUrl(PublicUtils.checkAndSetUrl(config.getBackUrl()));
        MultipartFile backImgFile = vio.getBackImgFile();
        List<String> oldImgList = new ArrayList<>();
        if (!ObjectUtils.isEmpty(backImgFile)) {
            oldImgList.add(oldConfig.getBackImg());
            config.setBackImg(AppFileUtil.uploadFile(backImgFile, AppConst.FILE_SAVE_APP2_CONFIG));
        } else {
            config.setBackImg(oldConfig.getBackImg());
        }
        MultipartFile buttonImgFile = vio.getButtonImgFile();
        if (!ObjectUtils.isEmpty(buttonImgFile)) {
            oldImgList.add(oldConfig.getButtonImg());
            config.setButtonImg(AppFileUtil.uploadFile(buttonImgFile, AppConst.FILE_SAVE_APP2_CONFIG));
        } else {
            config.setButtonImg(oldConfig.getButtonImg());
        }
        MultipartFile taskImgFile = vio.getTaskImgFile();
        if (!ObjectUtils.isEmpty(taskImgFile)) {
            oldImgList.add(oldConfig.getTaskImg());
            config.setTaskImg(AppFileUtil.uploadFile(taskImgFile, AppConst.FILE_SAVE_APP2_CONFIG));
        } else {
            config.setTaskImg(oldConfig.getTaskImg());
        }
        MultipartFile taskButtonImgFile = vio.getTaskButtonImgFile();
        if (!ObjectUtils.isEmpty(taskButtonImgFile)) {
            oldImgList.add(oldConfig.getTaskImg());
            config.setTaskButtonImg(AppFileUtil.uploadFile(taskButtonImgFile, AppConst.FILE_SAVE_APP2_CONFIG));
        } else {
            config.setTaskButtonImg(oldConfig.getTaskButtonImg());
        }
        if (!this.save(config)) {
            throw new RuntimeException("保存失败");
        }
        for (String oldImg : oldImgList) {
            AppFileUtil.delFileAndParentNullFileBySrc(oldImg);
        }
        // 更新缓存
        this.flushRedis(config);
        return 1;
    }

    @Override
    public String getBackUrlByRedis() {
        App2ConfigPo configPo = this.getByRedis();
        return configPo.getBackUrl();
    }

    @Override
    public Boolean getRealNameVerification() {
        App2ConfigPo byRedis = this.getByRedis();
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
