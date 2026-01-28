package com.ruoyi.app4GameTrial.po.config;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 游戏管理基础配置
 */
@Data
public class App4GameTrialConfigPo {

    /**
     * 渠道id
     */
    private String androidAppid;

    /**
     * Appsecret
     */
    private String androidAppsecret;

    /**
     * 服务端Key
     */
    private String androidServiceKey;

    /**
     * 渠道id
     */
    private String iosAppid;

    /**
     * Appsecret
     */
    private String iosAppsecret;

    /**
     * 服务端Key
     */
    private String iosServiceKey;

    /**
     * 佣金
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal commission;

    /**
     * 按钮文字
     */
    private String buttonText;

    /**
     * 获取广告列表
     */
    private String tryApiListUrl;

    /**
     * 我参与的广告列表
     */
    private String myActionAdListUrl;

    /**
     * 广告详情
     */
    private String tryApiAdInfoUrl;

    /**
     * 用户点击-下载APP
     */
    private String tryApiAdClickUrl;

    /**
     * 微信客服
     */
    private String serviceWeChat;

    /**
     * 实名审核
     */
    private String realNameVerification;

    /**
     * 提现说明
     */
    private String withdrawalInstructions;

}
