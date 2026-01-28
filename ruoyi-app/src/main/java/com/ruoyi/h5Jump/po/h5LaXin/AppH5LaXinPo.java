package com.ruoyi.h5Jump.po.h5LaXin;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.h5Jump.vio.h5LaXin.AppH5LaXinAddFormInputVio;
import lombok.Data;

import java.util.List;

@Data
public class AppH5LaXinPo {


    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 独立链接
     */
    private String url;

    /**
     * 备注
     */
    private String remark;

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
     * 排序
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long sort;

    /**
     * 状态
     */
    private String status;

    private List<AppH5LaXinAddFormInputVio> formInputList;

}
