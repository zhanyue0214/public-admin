package com.ruoyi.app.po.app.userBlacklist;

import lombok.Data;

@Data
public class AppUserBlacklistCheckPo {

    /**
     * appId
     */
    private String appId;

    /**
     * 支付宝用户id
     */
    private String userId;

    /**
     * openid
     */
    private String openid;

    public AppUserBlacklistCheckPo(String userId) {
        this.userId = userId;
    }

    public AppUserBlacklistCheckPo(String appId, String openid) {
        this.appId = appId;
        this.openid = openid;
    }
}
