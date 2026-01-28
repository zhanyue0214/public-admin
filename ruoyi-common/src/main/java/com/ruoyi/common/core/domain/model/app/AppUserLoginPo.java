package com.ruoyi.common.core.domain.model.app;

import lombok.Data;

@Data
public class AppUserLoginPo {

    private String id;
    private String appId;
    private String userName;

    private String loginType;
    private String userId;
    private String openid;

}
