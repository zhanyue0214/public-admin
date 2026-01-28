package com.ruoyi.app4GameTrial.po.userBalanceLog;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class App4UserBalanceLogPageSelectPo {


    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 原本余额
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal balanceBefore;

    /**
     * 变更余额
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal balanceChange;

    /**
     * 变更类型
     */
    private String type;
    private String typeText;

    /**
     * 状态
     */
    private String status;
    private String statusText;

    /**
     * 驳回理由
     */
    private String reasonForRejection;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

}
