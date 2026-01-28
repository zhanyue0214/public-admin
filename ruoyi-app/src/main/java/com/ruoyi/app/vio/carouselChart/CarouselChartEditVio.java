package com.ruoyi.app.vio.carouselChart;

import com.ruoyi.common.annotation.Excel;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author i
 */
@Data
public class CarouselChartEditVio {

    @NotNull(message = "id不能为空")
    private Long id;

    /**
     * 关联的appId
     */
    private String appId;

    private MultipartFile imgFile;

    @NotNull(message = "排序不能为空")
    private Long sort;

    @Excel(name = "跳转类型")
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
