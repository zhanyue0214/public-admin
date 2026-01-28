package com.ruoyi.app.domain;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.Version;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

/**
 * 用户实名对象 app_user_real_name
 *
 * @author ruoyi
 * @date 2025-10-25
 */
@Data
public class AppUserRealName extends MyDomain {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 用户表id
     */
    @Excel(name = "用户表id")
    private String userTbId;

    /**
     * 真实姓名
     */
    @Excel(name = "真实姓名")
    private String realName;

    /**
     * 身份证
     */
    @Excel(name = "身份证")
    private String idCard;

    /**
     * 手机号
     */
    @Excel(name = "手机号")
    private String phone;

    /**
     * QQ
     */
    @Excel(name = "QQ")
    private String qq;

    /**
     * 微信号
     */
    @Excel(name = "微信号")
    private String weChat;

    /**
     * 支付宝登录号
     */
    @Excel(name = "支付宝登录号")
    private String alipayLogonId;

    /**
     * 支付宝姓名
     */
    @Excel(name = "支付宝姓名")
    private String alipayName;

    /**
     * 状态
     */
    @Excel(name = "状态")
    private String status;

    /**
     * 驳回原因
     */
    @Excel(name = "驳回原因")
    private String reasonForRejection;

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
