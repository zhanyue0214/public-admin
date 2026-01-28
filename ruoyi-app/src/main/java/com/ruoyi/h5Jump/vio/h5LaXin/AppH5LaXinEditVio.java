package com.ruoyi.h5Jump.vio.h5LaXin;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 * @author i
 */
@Data
public class AppH5LaXinEditVio {

    @NotNull(message = "id不能为空")
    private Long id;

    @NotEmpty(message = "独立链接不能为空")
    private String url;

    private String remark;
    private String title;

    private MultipartFile backImgFile;

    private String buttonText;

    /**
     * 跳转h5地址
     */
    private String jumpH5;

    private Long sort;

    @NotEmpty(message = "状态不能为空")
    private String status;

    @NotEmpty(message = "表单内容为空")
    private String formInputListJson;

}
