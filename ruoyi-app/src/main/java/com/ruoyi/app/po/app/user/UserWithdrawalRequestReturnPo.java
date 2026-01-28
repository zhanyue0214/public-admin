package com.ruoyi.app.po.app.user;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserWithdrawalRequestReturnPo {

    /**
     * 任务是否完成
     */
    private Boolean isFinish;

    /**
     * 返回提示
     */
    private String resMes;

    /**
     * 余额
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal balanceNow;

}
