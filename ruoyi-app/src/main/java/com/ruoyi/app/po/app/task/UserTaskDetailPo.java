package com.ruoyi.app.po.app.task;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

/**
 * 任务详情
 */
@Data
public class UserTaskDetailPo extends TaskDraftPo {

    // 是否是发布者
    private Boolean isAuthor;
    // 是否已报名
    private Boolean isRegistration;
    // 任务图标
    private String img;
    // 类型
    private String typeString;
    // 支持设备
    private String equipmentString;

    /**
     * 接单限时
     */
    private String limitedTimeString;

    /**
     * 用户审核时间
     */
    private String reviewTimeString;

    /**
     * 做单次数
     */
    private String frequencyType;

    /**
     * 提示频率文字
     */
    private String frequencyText;

    /**
     * 状态
     */
    private String statusString;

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
    // 完成倒计时
    private Long countdownToEnd;
    // 报名表id
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long registrationId;

    private String registrationStatus;
    private String registrationStatusText;

}
