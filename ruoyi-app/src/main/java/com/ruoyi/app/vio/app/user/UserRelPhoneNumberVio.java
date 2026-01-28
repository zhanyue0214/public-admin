package com.ruoyi.app.vio.app.user;

import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class UserRelPhoneNumberVio {

    @NotEmpty(message = "关联手机号失败，response为空")
    private String response;

}
