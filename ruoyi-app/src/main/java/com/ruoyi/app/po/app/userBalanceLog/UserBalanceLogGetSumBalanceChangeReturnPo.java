package com.ruoyi.app.po.app.userBalanceLog;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class UserBalanceLogGetSumBalanceChangeReturnPo {

    private String userTbId;
    private BigDecimal sumBalanceChange;

}
