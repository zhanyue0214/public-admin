package com.ruoyi.app.po.app.alipay;

import lombok.Data;

@Data
public class AlipayLoginPo {

    /**
     * 登录方式
     * 1    openid
     * 2    userId
     */
    private String loginType;
    private String openid;
    private String userId;
    private String appId;

}
