package com.ruoyi.app.vio;

import lombok.Data;

import javax.validation.constraints.NotEmpty;

/**
 * @Author cjx
 * @Date 2024/6/24 16:49
 */
@Data
public class UpdateStatusStrVio {

    @NotEmpty(message = "id不能为空")
    private String id;

    @NotEmpty(message = "状态不能为空")
    private String status;

    private String type;

}
