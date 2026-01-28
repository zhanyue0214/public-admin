package com.ruoyi.h5Jump.po.openInterface;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.h5Jump.po.h5LaXinForm.AppH5LaXinFormRedisPo;
import lombok.Data;

import java.util.List;

@Data
public class App3GetPageMesByRedisPo {

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 页面标题
     */
    private String title;

    /**
     * 背景图
     */
    private String backImg;

    /**
     * 按钮文字
     */
    private String buttonText;

    /**
     * 跳转类型
     */
    private String jumpType;

    /**
     * 跳转h5地址
     */
    private String jumpH5;

    /**
     * 表单内容
     */
    private List<AppH5LaXinFormRedisPo> formList;

}
