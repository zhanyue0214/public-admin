package com.ruoyi.app2.po.config;

import lombok.Data;

@Data
public class App2ConfigPo {

    /**
     * 后台地址
     */
    private String backUrl;

    /**
     * 背景地址
     */
    private String backImg;

    /**
     * 按钮图片
     */
    private String buttonImg;

    /**
     * 任务背景图
     */
    private String taskImg;

    private String taskButtonImg;

    private String showAdIndex;

    private String realNameVerification;

    private String withdrawalInstructions;

}
