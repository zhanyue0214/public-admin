package com.ruoyi.app4GameTrial.po;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 游戏管理基础配置
 */
@Data
public class App4GameTrialGetPageMesPo {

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
     * 微信客服
     */
    private String serviceWeChat;

    /**
     * 提现说明
     */
    private String withdrawalInstructions;

}
