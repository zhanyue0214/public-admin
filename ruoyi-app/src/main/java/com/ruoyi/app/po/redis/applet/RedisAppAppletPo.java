package com.ruoyi.app.po.redis.applet;

import lombok.Data;

@Data
public class RedisAppAppletPo {

    /**
     * 模板类型
     */
    private String modelType;

    /**
     * 图文广告
     */
    private RedisAppAppletAdPo adMes;

    /**
     * 背景图片
     */
    private String backImg;
    /**
     * 按钮图片
     */
    private String buttonImg;
    /**
     * 任务背景
     */
    private String taskImg;
    /**
     * 任务按钮图片
     */
    private String taskButtonImg;

}
