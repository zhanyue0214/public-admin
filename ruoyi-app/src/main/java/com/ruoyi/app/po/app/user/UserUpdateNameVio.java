package com.ruoyi.app.po.app.user;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class UserUpdateNameVio {

    @NotNull(message = "名称不能为空")
    private String name;

}
