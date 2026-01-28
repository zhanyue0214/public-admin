package com.ruoyi.app.domain;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 提现规则对象 app_withdrawal_rules
 *
 * @author ruoyi
 * @date 2025-09-29
 */
@Data
public class AppWithdrawalRules extends MyDomain {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 提现金额
     */
    @Excel(name = "提现金额")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal amount;

    /**
     * 要求完成高佣任务数
     */
    @Excel(name = "要求完成高佣任务数")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long myTaskCount;

    /**
     * 排序
     */
    @Excel(name = "排序")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long sort;

    /**
     * 状态
     */
    @Excel(name = "状态")
    private String status;

    /**
     * 删除
     */
    @TableLogic
    private String delFlag;

}
