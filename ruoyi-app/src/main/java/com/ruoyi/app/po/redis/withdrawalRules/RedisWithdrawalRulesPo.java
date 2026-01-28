package com.ruoyi.app.po.redis.withdrawalRules;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class RedisWithdrawalRulesPo {

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 提现金额
     */
    private BigDecimal amount;

    /**
     * 要求完成高佣任务数
     */
    private Long myTaskCount;

}
