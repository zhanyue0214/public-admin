package com.ruoyi.app.po.app.userTask;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class UserTaskGetUserTaskListPo {

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;
    private String img;
    private String title;
    private String subTitle;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal money;

    // 剩余任务数
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long remainder;
    /**
     * 任务数
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long numberOfTask;
    /**
     * 当前效报名数
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long currentNumberOfRegistrations;

    private String buttonText;

}
