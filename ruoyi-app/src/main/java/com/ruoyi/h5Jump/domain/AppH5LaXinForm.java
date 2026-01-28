package com.ruoyi.h5Jump.domain;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.Version;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

/**
 * H5落地页单内容对象 app_h5_la_xin_form
 *
 * @author ruoyi
 * @date 2025-11-09
 */
@Data
public class AppH5LaXinForm extends MyDomain {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 拉新表id
     */
    @Excel(name = "拉新表id")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long laXinId;

    /**
     * 名称
     */
    @Excel(name = "名称")
    private String name;

    /**
     * 类型
     */
    @Excel(name = "类型")
    private String valueType;

    /**
     * 关联表id
     */
    @Excel(name = "关联表id")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long relId;

    /**
     * 必填
     */
    @Excel(name = "必填")
    private String notNull;

    /**
     * 排序
     */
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
