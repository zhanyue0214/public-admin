package com.ruoyi.framework.vio.login;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 登录
 *
 * @author i
 */
@Data
public class AppByCodeVio {

    @NotBlank(message = "code不能为空")
    private String code;

    @NotBlank(message = "appId不能为空")
    private String appId;

}
