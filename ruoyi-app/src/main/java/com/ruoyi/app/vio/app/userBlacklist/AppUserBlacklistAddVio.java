package com.ruoyi.app.vio.app.userBlacklist;

import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class AppUserBlacklistAddVio {

    @NotEmpty(message = "类型不能为空")
    private String type;
    private String appId;
    private String userId;
    private String openid;

}
