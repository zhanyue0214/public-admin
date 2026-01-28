package com.ruoyi.app.po.app.user;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class UserGetBalancePo {

    /**
     * 余额
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal balance;

    /**
     * 累计提现
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal accumulatedWithdrawal;

}
