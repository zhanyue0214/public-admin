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
 * 高佣任务报名对象 app_user_task_registration
 *
 * @author ruoyi
 * @date 2025-10-08
 */
@Data
public class AppUserTaskRegistration extends MyDomain {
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
     * 任务id
     */
    @Excel(name = "任务id")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long taskId;

    /**
     * 发布者审核时间
     */
    @Excel(name = "发布者审核时间")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long reviewTime;

    /**
     * 任务佣金
     */
    @Excel(name = "任务佣金")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal commission;

    /**
     * 驳回理由
     */
    @Excel(name = "驳回理由")
    private String reasonForRejection;

    /**
     * 驳回截图
     */
    @Excel(name = "驳回截图")
    private String reasonForImg;

    /**
     * 是否投诉
     */
    @Excel(name = "是否投诉")
    private String isComplaint;

    /**
     * 用户提交时间
     */
    @Excel(name = "用户提交时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date submitTime;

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
