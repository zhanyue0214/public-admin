package com.ruoyi.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.app.domain.AppCarouselChart;
import com.ruoyi.app.po.redis.carouselChart.RedisCarouselChartPo;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app.vio.carouselChart.CarouselChartAddVio;
import com.ruoyi.app.vio.carouselChart.CarouselChartEditVio;

import java.util.List;

/**
 * 轮播图Service接口
 *
 * @author ruoyi
 * @date 2025-09-27
 */
public interface IAppCarouselChartService extends IService<AppCarouselChart> {
    /**
     * 查询轮播图
     *
     * @param id 轮播图主键
     * @return 轮播图
     */
    public AppCarouselChart selectAppCarouselChartById(Long id);

    /**
     * 查询轮播图列表
     *
     * @param appCarouselChart 轮播图
     * @return 轮播图集合
     */
    public List<AppCarouselChart> selectAppCarouselChartList(AppCarouselChart appCarouselChart);

    /**
     * 新增轮播图
     *
     * @param vio 轮播图
     * @return 结果
     */
    public boolean insertAppCarouselChart(CarouselChartAddVio vio);

    /**
     * 修改轮播图
     *
     * @param vio 轮播图
     * @return 结果
     */
    public boolean updateAppCarouselChart(CarouselChartEditVio vio);

    /**
     * 根据id获取数据
     *
     * @param id 轮播图主键
     * @return 轮播图
     */
    public AppCarouselChart getMesById(Long id);

    /**
     * 批量删除(伪删除)
     *
     * @param ids 需要删除的轮播图主键集合
     * @return 结果
     */
    public boolean deleteByIds(Long[] ids);

    /**
     * 修改状态
     *
     * @param vio 修改内容
     * @return 结果
     */
    boolean updateStatus(UpdateStatusVio vio);

    /**
     * 删除指定appId的redis缓存
     *
     * @param appId 删除的appId
     */
    void delRedis(String appId);

    /**
     * 获取redis缓存数据（首页）
     *
     * @return 缓存数据
     */
    List<RedisCarouselChartPo> listByRedisByAppId(String appId);

}
