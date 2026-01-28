package com.ruoyi.app.domain;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

/**
 * 轮播图对象 app_carousel_chart
 *
 * @author ruoyi
 * @date 2025-09-27
 */
@Data
public class AppCarouselChart extends MyDomain {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 关联的appId
     */
    @Excel(name = "关联的appId")
    private String appId;

    /**
     * 图片地址
     */
    @Excel(name = "图片地址")
    private String img;

    /**
     * 排序
     */
    @Excel(name = "排序")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long sort;

    /**
     * 跳转类型
     */
    @Excel(name = "跳转类型")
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

    /**
     * 状态
     */
    @Excel(name = "状态")
    private String status;

    /**
     * 删除
     */
    @TableLogic
    private String delFlag;

}
