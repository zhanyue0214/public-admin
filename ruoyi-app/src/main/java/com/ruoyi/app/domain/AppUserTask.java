package com.ruoyi.app.domain;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.Version;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 高佣任务对象 app_user_task
 *
 * @author ruoyi
 * @date 2025-10-04
 */
@Data
public class AppUserTask extends MyDomain {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 用户表id
     */
    @Excel(name = "用户表id")
    private String userTbId;

    /**
     * 任务图标
     */
    @Excel(name = "任务图标")
    private String img;

    /**
     * 类型
     */
    @Excel(name = "类型")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long type;

    /**
     * 支持设备
     */
    @Excel(name = "支持设备")
    private String equipment;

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
     * 说明
     */
    @Excel(name = "说明")
    private String projectDescription;

    /**
     * 接单限时
     */
    @Excel(name = "接单限时")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long limitedTime;

    /**
     * 用户审核时间
     */
    @Excel(name = "用户审核时间")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long reviewTime;

    /**
     * 做单次数
     */
    @Excel(name = "做单次数")
    private String frequencyType;

    /**
     * 重复次数
     */
    @Excel(name = "重复次数")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long numberOfRepetitions;

    /**
     * 用户提交审核时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "用户提交审核时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date submissionReviewTime;

    /**
     * 后台审核时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "后台审核时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date backendReviewTime;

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
     * 驳回理由
     */
    @Excel(name = "驳回理由")
    private String reasonForRejection;

    /**
     * 排序
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long sort;

    /**
     * 状态
     */
    @Excel(name = "状态")
    private String status;

    /**
     * 版本号
     */
    @Version
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long version;

    /**
     * 删除
     */
    @TableLogic
    private String delFlag;

}
