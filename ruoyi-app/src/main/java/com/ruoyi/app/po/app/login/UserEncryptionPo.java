package com.ruoyi.app.po.app.login;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class UserEncryptionPo {

    /**
     * 用户ID
     */
    private String id;

    private String img;
    private String userName;

    /**
     * 余额
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal balance;

    /**
     * 会员状态
     */
    private String vipStatus;

    /**
     * 累计提现
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal accumulatedWithdrawal;
    private String token;
    // 登录类型
    private String loginType;
    // 是否关联手机号
    private boolean relPhone;
    // 实名认证状态
    private String realNameStatus;

}
