package com.ruoyi.app.vio.user;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class UserUpdateVio {

    @NotBlank(message = "id不能为空")
    private String id;

    @NotBlank(message = "昵称不能为空")
    private String userName;

    @NotBlank(message = "会员状态不能为空")
    private String vipStatus;

    @NotBlank(message = "状态不能为空")
    private String status;

}
