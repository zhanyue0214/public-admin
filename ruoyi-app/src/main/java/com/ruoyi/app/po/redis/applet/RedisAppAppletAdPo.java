package com.ruoyi.app.po.redis.applet;

import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.util.List;

@Data
public class RedisAppAppletAdPo {

    /**
     * 图文广告
     */
    @Excel(name = "图文广告")
    private String ad1SpaceCode;

    /**
     * 信息流广告
     */
    @Excel(name = "信息流广告")
    private String ad2SpaceCode;

    /**
     * 全屏广告
     */
    @Excel(name = "全屏广告")
    private String ad3SpaceCode;

    /**
     * 激励广告
     */
    @Excel(name = "激励广告")
    private String ad4SpaceCode;

    /**
     * 任务广告
     */
    @Excel(name = "任务广告")
    private String ad5SpaceCode;

    /**
     * 广告任务不展示的taskCategory
     */
    private List<String> ad5NotTaskCategoryList;

    /**
     * 插屏广告
     */
    @Excel(name = "插屏广告")
    private String ad6SpaceCode;

    /**
     * 不重复任务开关
     */
    private String doNotRepeatTasksStatus;

}
