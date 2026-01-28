package com.ruoyi.app.po.app.task;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @Description 任务广告完成状态查询返回参数
 * @Author i
 * @Date 2024/6/26 16:29
 */
@Data
public class TaskCheckReturnPo {

    /**
     * 任务是否完成
     */
    private Boolean isFinish;
    /**
     * 返回提示
     */
    private String resMes;

    /**
     * 任务奖励金额
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal balanceAdd;

    /**
     * 余额
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal balanceNow;

}
