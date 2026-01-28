package com.ruoyi.app.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 用户余额变更对象 app_user_balance_log
 *
 * @author ruoyi
 * @date 2025-09-28
 */
@Data
public class AppUserBalanceLog extends MyDomain {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 用户id
     */
    @Excel(name = "用户表id")
    private String userTbId;

    /**
     * 原本余额
     */
    @Excel(name = "原本余额")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal balanceBefore;

    /**
     * 变更余额
     */
    @Excel(name = "变更余额")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal balanceChange;

    /**
     * 累计提现
     */
    @Excel(name = "累计提现")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal balanceAfter;

    /**
     * 变更类型
     */
    @Excel(name = "变更类型")
    private String type;

    /**
     * 任务广告id
     */
    @Excel(name = "任务广告id")
    private String taskId;

    /**
     * 提现规则id
     */
    @Excel(name = "提现规则id")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long withdrawalRulesId;

    /**
     * 是否为游戏任务
     */
    @Excel(name = "是否为游戏任务")
    private String isGameTask;

    /**
     * 状态
     */
    @Excel(name = "状态")
    private String status;

    /**
     * 是否需要审核
     */
    @Excel(name = "是否需要审核")
    private String needReviewStatus;

    /**
     * 驳回理由
     */
    @Excel(name = "驳回理由")
    private String reasonForRejection;

    /**
     * 审核者
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String reviewBy;

    /**
     * 审核时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date reviewTime;

    /**
     * 二次效验标签
     */
    @Excel(name = "二次效验")
    private String secondaryVerificationLabel;

    /**
     * 删除
     */
    @TableLogic
    private String delFlag;

}
