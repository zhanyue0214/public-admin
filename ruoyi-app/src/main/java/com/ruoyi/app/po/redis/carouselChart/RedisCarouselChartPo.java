package com.ruoyi.app.po.redis.carouselChart;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

/**
 * @Description redis缓存轮播图列表
 * @Author i
 * @Date 2024/5/20 23:11
 */
@Data
public class RedisCarouselChartPo {

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /** 图片地址 */
    private String img;

    /**
     * 跳转类型
     */
    private String jumpType;

    /**
     * 跳转h5地址
     */
    private String jumpH5;

    /**
     * 跳转小程序appId
     */
    private String jumpAppletAppid;

    /**
     * 跳转小程序path
     */
    private String jumpAppletPath;

    /**
     * 跳转自定义任务
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long jumpTaskId;

}
