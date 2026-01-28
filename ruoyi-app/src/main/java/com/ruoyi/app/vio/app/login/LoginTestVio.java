package com.ruoyi.app.vio.app.login;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class LoginTestVio {


    @NotBlank(message = "appId不能为空")
    private String appId;
    private String userId;
    private String openid;

}
