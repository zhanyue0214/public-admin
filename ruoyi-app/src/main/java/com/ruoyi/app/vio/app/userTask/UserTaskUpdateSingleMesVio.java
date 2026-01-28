package com.ruoyi.app.vio.app.userTask;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class UserTaskUpdateSingleMesVio {

    @NotNull(message = "id不能为空")
    private Long id;

    @NotBlank(message = "修改的字段不能为空")
    private String key;

    private String mes;

}
