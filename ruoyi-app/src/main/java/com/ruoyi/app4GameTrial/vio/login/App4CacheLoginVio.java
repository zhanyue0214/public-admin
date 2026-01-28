package com.ruoyi.app4GameTrial.vio.login;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class App4CacheLoginVio {

    @NotNull(message = "登录过期，请重新登录")
    private Long id;
    @NotBlank(message = "登录过期，请重新登录")
    private String code;

}
