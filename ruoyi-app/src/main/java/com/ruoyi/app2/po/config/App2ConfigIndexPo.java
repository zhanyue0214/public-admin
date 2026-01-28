package com.ruoyi.app2.po.config;

import lombok.Data;

import java.util.List;

@Data
public class App2ConfigIndexPo {

    /**
     * 背景地址
     */
    private String backImg;

    /**
     * 按钮图片
     */
    private String buttonImg;

    /**
     * 弹窗任务背景
     */
    private String taskImg;

    private String taskButtonImg;

    /**
     * 任务完成弹窗
     */
    private List<Integer> showAdIndexList;

    /**
     * 提现说明
     */
    private List<String> withdrawalInstructions;

}
