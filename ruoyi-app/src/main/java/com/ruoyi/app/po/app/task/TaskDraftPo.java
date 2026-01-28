package com.ruoyi.app.po.app.task;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 任务草稿
 */
@Data
public class TaskDraftPo {

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 类型
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long type;

    /**
     * 支持设备
     */
    private String equipment;

    /**
     * 名称
     */
    private String projectName;

    /**
     * 标题
     */
    private String projectTitle;

    /**
     * 说明
     */
    private String projectDescription;

    /**
     * 接单限时
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long limitedTime;

    /**
     * 用户审核时间
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long reviewTime;

    /**
     * 做单次数
     */
    private String frequencyType;

    /**
     * 重复次数
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long numberOfRepetitions;

    /**
     * 后台审核时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date backendReviewTime;

    /**
     * 任务佣金
     */
    private BigDecimal commission;

    /**
     * 任务数
     */
    private Long numberOfTask;

    /**
     * 排序
     */
    private Long sort;

    /**
     * 状态
     */
    private String status;

    /**
     * 步骤
     */
    private List<UserTaskStepPo> stepList;

}
