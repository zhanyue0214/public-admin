package com.ruoyi.app.domain;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.Version;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

/**
 * 用户id生成对象 app_user_id
 *
 * @author ruoyi
 * @date 2025-10-19
 */
@Data
public class AppUserId extends MyDomain {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 字符串
     */
    @Excel(name = "字符串")
    private String textMes;

    /**
     * 数字
     */
    @Excel(name = "数字")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long numberMes;

    /**
     * 版本号
     */
    @Excel(name = "版本号")
    @Version
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long version;

    /**
     * 删除
     */
    @TableLogic
    private String delFlag;

}
