package com.ruoyi.app.po.app.user;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class UserWithdrawalRequestVio {

    @NotNull(message = "id不能为空")
    private Long id;
    private String alipayLogonId;
    private String realName;

}
