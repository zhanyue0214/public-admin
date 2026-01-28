package com.ruoyi.app.po.app.user;

import com.ruoyi.common.app.AppConst;
import lombok.Data;

@Data
public class UserGetAlipayLoginIdMesPo {

    /**
     * 支付宝登录号
     */
    private String alipayLogonId;

    /**
     * 真实姓名
     */
    private String realName;

}
