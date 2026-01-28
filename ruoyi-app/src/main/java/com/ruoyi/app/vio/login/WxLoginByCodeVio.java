package com.ruoyi.app.vio.login;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 登录
 *
 * @author i
 */
@Data
public class WxLoginByCodeVio {

    @NotBlank(message = "code不能为空")
    private String code;

}
