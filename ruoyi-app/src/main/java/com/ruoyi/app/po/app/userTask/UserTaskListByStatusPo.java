package com.ruoyi.app.po.app.userTask;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class UserTaskListByStatusPo {

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 类型
     */
    @Excel(name = "类型")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long type;

    /**
     * 任务图标
     */
    @Excel(name = "任务图标")
    private String img;

    /**
     * 名称
     */
    @Excel(name = "名称")
    private String projectName;

    /**
     * 标题
     */
    @Excel(name = "标题")
    private String projectTitle;
    /**
     * 任务佣金
     */
    @Excel(name = "任务佣金")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal commission;

    /**
     * 任务数
     */
    @Excel(name = "任务数")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long numberOfTask;

    /**
     * 任务完成数
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long numberOfTasksCompleted;

    /**
     * 当前效报名数
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long currentNumberOfRegistrations;

    /**
     * 待审核数
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long numberPendingReview;

    /**
     * 待提交数
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long numberOfPendingSubmissions;

    /**
     * 用户提交审核时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date submissionReviewTime;

    /**
     * 驳回理由
     */
    private String reasonForRejection;

    /**
     * 状态
     */
    @Excel(name = "状态")
    private String status;



}
