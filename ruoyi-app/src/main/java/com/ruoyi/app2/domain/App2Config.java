package com.ruoyi.app2.domain;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.Version;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

/**
 * 小程序2基础配置对象 app2_config
 *
 * @author ruoyi
 * @date 2025-10-22
 */
@Data
public class App2Config extends MyDomain {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 后台地址
     */
    @Excel(name = "后台地址")
    private String backUrl;

    /**
     * 背景图片
     */
    @Excel(name = "背景图片")
    private String backImg;

    /**
     * 按钮图片
     */
    @Excel(name = "按钮图片")
    private String buttonImg;

    /**
     * 弹窗任务背景
     */
    @Excel(name = "弹窗任务背景")
    private String taskImg;

    /**
     * 任务按钮图片
     */
    @Excel(name = "任务按钮图片")
    private String taskButtonImg;

    /**
     * 任务完成弹窗
     */
    @Excel(name = "任务完成弹窗")
    private String showAdIndex;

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
