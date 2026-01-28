package com.ruoyi.app4GameTrial.domain;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.Version;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 闲玩回调对象 app4_game_trial_call_back
 *
 * @author ruoyi
 * @date 2025-12-12
 */
@Data
public class App4GameTrialCallBack extends MyDomain {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 开发者ID
     */
    @Excel(name = "开发者ID")
    private String appid;

    /**
     * 订单编号
     */
    @Excel(name = "订单编号")
    private String ordernum;

    /**
     * 任务奖励类型
     */
    @Excel(name = "任务奖励类型")
    private String adtype;

    /**
     * 广告图片
     */
    @Excel(name = "广告图片")
    private String adicon;

    /**
     * 用户id
     */
    @Excel(name = "用户id")
    private String appsign;

    /**
     * 平台总佣金
     */
    @Excel(name = "平台总佣金")
    private String price;

    /**
     * 用户建议佣金
     */
    @Excel(name = "用户建议佣金")
    private String money;

    /**
     * 用户实际佣金
     */
    @Excel(name = "用户实际佣金")
    private BigDecimal commission;

    /**
     * 用户获得奖励时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "用户获得奖励时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date itime;

    /**
     * 状态
     */
    @Excel(name = "状态")
    private String status;

    /**
     * 回调内容
     */
    @Excel(name = "回调内容")
    private String mes;

    /**
     * 失败原因
     */
    @Excel(name = "失败原因")
    private String errMes;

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
