package com.ruoyi.app.domain;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.Version;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

/**
 * 协议管理对象 app_agreement
 *
 * @author ruoyi
 * @date 2025-10-03
 */
@Data
public class AppAgreement extends MyDomain {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 协议key
     */
    @Excel(name = "协议key")
    private String myKey;

    /**
     * 名称
     */
    @Excel(name = "名称")
    private String name;

    /**
     * 页面标题
     */
    @Excel(name = "页面标题")
    private String title;

    /**
     * 页面内容
     */
    @Excel(name = "页面内容")
    private String mes;

    /**
     * 状态
     */
    @Excel(name = "状态")
    private String status;

    /**
     * 版本号
     */
    @Version
    private Long version;

    /**
     * 删除
     */
    @TableLogic
    private String delFlag;

}
