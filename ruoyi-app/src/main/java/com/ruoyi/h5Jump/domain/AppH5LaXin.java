package com.ruoyi.h5Jump.domain;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.Version;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

/**
 * H5落地页对象 app_h5_la_xin
 *
 * @author ruoyi
 * @date 2025-11-09
 */
@Data
public class AppH5LaXin extends MyDomain {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 独立链接
     */
    @Excel(name = "独立链接")
    private String url;

    /**
     * 备注
     */
    @Excel(name = "备注")
    private String remark;

    /**
     * 页面标题
     */
    @Excel(name = "页面标题")
    private String title;

    /**
     * 背景图
     */
    @Excel(name = "背景图")
    private String backImg;

    /**
     * 按钮文字
     */
    @Excel(name = "按钮文字")
    private String buttonText;

    /**
     * 跳转类型
     */
    @Excel(name = "跳转类型")
    private String jumpType;

    /**
     * 跳转h5地址
     */
    @Excel(name = "跳转h5地址")
    private String jumpH5;

    /**
     * 排序
     */
    @Excel(name = "排序")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long sort;

    /**
     * 状态
     */
    @Excel(name = "状态")
    private String status;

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
