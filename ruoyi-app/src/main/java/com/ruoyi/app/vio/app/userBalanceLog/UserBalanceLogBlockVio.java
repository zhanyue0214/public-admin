package com.ruoyi.app.vio.app.userBalanceLog;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class UserBalanceLogBlockVio {

    @NotNull(message = "用户表id不能为空")
    private String userTbId;

}
