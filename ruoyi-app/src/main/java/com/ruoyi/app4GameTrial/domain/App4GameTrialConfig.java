package com.ruoyi.app4GameTrial.domain;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 游戏管理基础配置对象 app3_game_trial_config
 *
 * @author ruoyi
 * @date 2025-11-13
 */
@Data
public class App4GameTrialConfig extends MyDomain {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 渠道id
     */
    @Excel(name = "渠道id")
    private String androidAppid;

    /**
     * Appsecret
     */
    @Excel(name = "Appsecret")
    private String androidAppsecret;

    /**
     * 服务端Key
     */
    @Excel(name = "服务端Key")
    private String androidServiceKey;

    /**
     * 渠道id
     */
    @Excel(name = "渠道id")
    private String iosAppid;

    /**
     * Appsecret
     */
    @Excel(name = "Appsecret")
    private String iosAppsecret;

    /**
     * 服务端Key
     */
    @Excel(name = "服务端Key")
    private String iosServiceKey;

    /**
     * 佣金
     */
    @Excel(name = "佣金")
    private BigDecimal commission;

    /**
     * 按钮文字
     */
    @Excel(name = "按钮文字")
    private String buttonText;

    /**
     * 获取广告列表
     */
    @Excel(name = "获取广告列表")
    private String tryApiListUrl;

    /**
     * 我参与的广告列表
     */
    @Excel(name = "我参与的广告列表")
    private String myActionAdListUrl;

    /**
     * 广告详情
     */
    @Excel(name = "广告详情")
    private String tryApiAdInfoUrl;

    /**
     * 用户点击-下载APP
     */
    @Excel(name = "用户点击-下载APP")
    private String tryApiAdClickUrl;

    /**
     * 微信客服
     */
    @Excel(name = "微信客服")
    private String serviceWeChat;

    /**
     * 实名审核
     */
    @Excel(name = "实名审核")
    private String realNameVerification;

    /**
     * 提现说明
     */
    @Excel(name = "提现说明")
    private String withdrawalInstructions;

    /**
     * 删除
     */
    @TableLogic
    private String delFlag;

}
