package com.ruoyi.app.po.app.user;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.AppUser;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class userPageSelectPo extends AppUser {

    /**
     * 累计提现
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal accumulatedWithdrawal;

}
