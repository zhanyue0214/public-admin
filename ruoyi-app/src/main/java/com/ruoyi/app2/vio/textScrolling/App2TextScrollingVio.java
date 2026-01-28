package com.ruoyi.app2.vio.textScrolling;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class App2TextScrollingVio {

    @NotNull(message = "文字内容不能为空")
    private String mes;

    @NotNull(message = "排序不能为空")
    private Long sort;

    /** 状态（0停用 1正常） */
    @NotBlank(message = "状态不能为空")
    private String status;

}
