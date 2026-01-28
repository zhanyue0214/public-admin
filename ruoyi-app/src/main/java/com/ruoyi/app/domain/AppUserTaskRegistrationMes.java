package com.ruoyi.app.domain;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.Version;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

/**
 * 高佣任务用户提交内容对象 app_user_task_registration_mes
 *
 * @author ruoyi
 * @date 2025-10-10
 */
@Data
public class AppUserTaskRegistrationMes extends MyDomain {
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
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private String userTbId;

    /**
     * 报名id
     */
    @Excel(name = "报名id")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long registrationId;

    /**
     * 任务id
     */
    @Excel(name = "任务id")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long taskId;

    /**
     * 任务步骤id
     */
    @Excel(name = "任务步骤id")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long taskStepId;

    /**
     * 步骤说明
     */
    @Excel(name = "步骤说明")
    private String instructions;

    /**
     * 排序
     */
    @Excel(name = "排序")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long sort;

    /**
     * 用户提交的文字
     */
    @Excel(name = "用户提交的文字")
    private String textMes;

    /**
     * 用户提交的图片
     */
    @Excel(name = "用户提交的图片")
    private String imgPath;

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
