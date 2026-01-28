package com.ruoyi.h5Jump.domain;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.Version;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

/**
 * 提交数据对象 app_h5_la_xin_form_user_submit
 *
 * @author ruoyi
 * @date 2025-11-09
 */
@Data
public class AppH5LaXinFormUserSubmit extends MyDomain {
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
     * 备注
     */
    @Excel(name = "备注")
    private String remark;

    /**
     * 提交内容
     */
    @Excel(name = "提交内容")
    private String mes;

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
