package com.ruoyi.app4GameTrial.po.user;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class App4LoginPo {

    /**
     * 用户ID
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;
    private String img;
    private String userName;
    // 登录临时密码（与pwd_temporary等同）
    private String code;
    // 实名认证状态
    private String realNameStatus;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal balance;
    private String token;


}
