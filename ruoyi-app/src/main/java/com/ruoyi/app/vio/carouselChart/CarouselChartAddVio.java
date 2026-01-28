package com.ruoyi.app.vio.carouselChart;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class CarouselChartAddVio {

    /**
     * 关联的appId
     */
    private String appId;

    @NotNull(message = "图片不能为空")
    private MultipartFile imgFile;

    @NotNull(message = "排序不能为空")
    private Long sort;

    @NotBlank(message = "跳转类型不能为空")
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
    private Long jumpTaskId;

    /** 状态（0停用 1正常） */
    @NotBlank(message = "状态不能为空")
    private String status;

}
