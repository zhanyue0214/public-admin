package com.ruoyi.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.common.util.AppFileUtil;
import com.ruoyi.app.domain.AppCarouselChart;
import com.ruoyi.app.mapper.AppCarouselChartMapper;
import com.ruoyi.app.po.redis.carouselChart.RedisCarouselChartPo;
import com.ruoyi.app.service.IAppCarouselChartService;
import com.ruoyi.app.service.IAppConfigService;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app.vio.carouselChart.CarouselChartAddVio;
import com.ruoyi.app.vio.carouselChart.CarouselChartEditVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 轮播图Service业务层处理
 *
 * @author ruoyi
 * @date 2025-09-27
 */
@Service
public class AppCarouselChartServiceImpl extends ServiceImpl<AppCarouselChartMapper, AppCarouselChart> implements IAppCarouselChartService {

    @Autowired
    private RedisCache redisCache;
    @Autowired
    private IAppConfigService appConfigService;

    /**
     * 查询轮播图
     *
     * @param id 轮播图主键
     * @return 轮播图
     */
    @Override
    public AppCarouselChart selectAppCarouselChartById(Long id) {
        AppCarouselChart mesById = this.getMesById(id);
        mesById.setImg(appConfigService.getBackUrlByRedis() + mesById.getImg());
        return mesById;
    }

    /**
     * 查询轮播图列表
     *
     * @param appCarouselChart 轮播图
     * @return 轮播图
     */
    @Override
    public List<AppCarouselChart> selectAppCarouselChartList(AppCarouselChart appCarouselChart) {
        return this.getBaseMapper().selectAppCarouselChartList(appCarouselChart);
    }

    /**
     * 新增轮播图
     *
     * @param vio 轮播图
     * @return 结果
     */
    @Override
    public boolean insertAppCarouselChart(CarouselChartAddVio vio) {
        // 保存图片
        String fileName = AppFileUtil.uploadFile(vio.getImgFile(), AppConst.FILE_SAVE_APP_CAROUSEL_CHART);
        // 保存数据
        AppCarouselChart newTb = new AppCarouselChart();
        BeanUtils.copyProperties(vio, newTb);
        newTb.setImg(fileName);
        newTb.setCreateTime(DateUtils.getNowDate());
        boolean save = this.save(newTb);
        this.delRedis(vio.getAppId());
        return save;
    }

    /**
     * 修改轮播图
     *
     * @param vio 轮播图
     * @return 结果
     */
    @Override
    public boolean updateAppCarouselChart(CarouselChartEditVio vio) {
        AppCarouselChart mesById = this.getMesById(vio.getId());
        boolean imgUpdate = false;
        String oldImg = mesById.getImg();
        BeanUtils.copyProperties(vio, mesById);
        if (!ObjectUtils.isEmpty(vio.getImgFile())) {
            // 有修改图片
            imgUpdate = true;
            // 保存图片
            mesById.setImg(AppFileUtil.uploadFile(vio.getImgFile(), AppConst.FILE_SAVE_APP_CAROUSEL_CHART));
        }
        boolean b = this.updateById(mesById);
        if (imgUpdate && !com.ruoyi.common.utils.StringUtils.isNull(oldImg)) {
            // 删除旧文件
            AppFileUtil.delFileAndParentNullFileBySrc(oldImg);
        }
        this.delRedis(vio.getAppId());
        return b;
    }

    /**
     * 根据id获取数据
     *
     * @param id 轮播图主键
     * @return 轮播图
     */
    @Override
    public AppCarouselChart getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        AppCarouselChart byId = this.getById(id);
        if (ObjectUtils.isEmpty(byId)) {
            throw new RuntimeException("未找到对应数据");
        }
        byId.setImg(byId.getImg());
        return byId;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteByIds(Long[] ids) {
        if (ObjectUtils.isEmpty(ids)) {
            throw new RuntimeException("id不能为空");
        }
        LambdaQueryWrapper<AppCarouselChart> lamQ = Wrappers.lambdaQuery();
        lamQ.in(AppCarouselChart::getId, Arrays.asList(ids));
        List<AppCarouselChart> list = this.list(lamQ);
        if (CollectionUtils.isEmpty(list)) {
            throw new RuntimeException("未找到对应数据");
        }
        List<String> oldImgList = new ArrayList<>();
        List<String> delAppIdList = new ArrayList<>();
        list.forEach(item -> {
            oldImgList.add(item.getImg());
            delAppIdList.add(item.getAppId());
            item.setDelFlag(AppConst.IS_DEL_TRUE);
        });
        boolean b = this.removeBatchByIds(Arrays.asList(ids));
        if (b) {
            for (String oldImg : oldImgList) {
                AppFileUtil.delFileAndParentNullFileBySrc(oldImg);
            }
            for (String s : delAppIdList) {
                this.delRedis(s);
            }
        }
        return b;
    }

    @Override
    public boolean updateStatus(UpdateStatusVio vio) {
        AppCarouselChart mesById = this.getMesById(vio.getId());
        mesById.setStatus(vio.getStatus());
        boolean b = this.updateById(mesById);
        if (b) {
            this.delRedis(mesById.getAppId());
        }
        return b;
    }

    @Override
    public void delRedis(String appId) {
        String redisKey = this.getRedisKey(appId);
        if (StringUtils.isEmpty(appId)) {
            // 删除指定目录底下的所有
            redisKey = redisKey + ":*";
            redisCache.deleteKeysByPattern(redisKey);
        } else {
            // 删除指定单个
            redisCache.deleteObject(redisKey);
        }
    }

    @Override
    public List<RedisCarouselChartPo> listByRedisByAppId(String appId) {
        if (StringUtils.isEmpty(appId)) {
            return new ArrayList<>();
        }
        String redisKey = this.getRedisKey(appId);
        List<RedisCarouselChartPo> pos = redisCache.getCacheObject(redisKey);
        if (null == pos) {
            LambdaQueryWrapper<AppCarouselChart> lamQ = Wrappers.lambdaQuery();
            lamQ.and(a -> a.eq(AppCarouselChart::getAppId, appId).or().isNull(AppCarouselChart::getAppId).or().eq(AppCarouselChart::getAppId, ""));
            lamQ.eq(AppCarouselChart::getDelFlag, AppConst.IS_DEL_FALSE);
            lamQ.eq(AppCarouselChart::getStatus, AppConst.STATUS_TRUE);
            lamQ.orderByAsc(AppCarouselChart::getSort);
            List<AppCarouselChart> list = this.list(lamQ);
            pos = new ArrayList<>();
            String baseUrl = this.appConfigService.getBackUrlByRedis();
            for (AppCarouselChart appCarouselChart : list) {
                RedisCarouselChartPo po = new RedisCarouselChartPo();
                BeanUtils.copyProperties(appCarouselChart, po);
                if (!StringUtils.isEmpty(po.getImg()) && !po.getImg().startsWith("http")) {
                    po.setImg(baseUrl + po.getImg());
                }
                pos.add(po);
            }
            // 有效期1天
            redisCache.setCacheObject(redisKey, pos, 1, TimeUnit.DAYS);
        } else {
            // 1天内有人访问就续期
            redisCache.expire(redisKey, 1, TimeUnit.DAYS);
        }
        return pos;
    }

    private String getRedisKey(String appId) {
        if (StringUtils.isEmpty(appId)) {
            return AppConst.REDIS_LIST_TB_CAROUSEL_CHART;
        }
        return AppConst.REDIS_LIST_TB_CAROUSEL_CHART + ":" + appId;
    }

    /**
     * 获取查询的LambdaQueryWrapper
     *
     * @return 查询的LambdaQueryWrapper
     */
    private LambdaQueryWrapper<AppCarouselChart> getLamQ() {
        LambdaQueryWrapper<AppCarouselChart> lamQ = Wrappers.lambdaQuery();
        lamQ.orderByDesc(AppCarouselChart::getCreateTime);
        return lamQ;
    }

}
