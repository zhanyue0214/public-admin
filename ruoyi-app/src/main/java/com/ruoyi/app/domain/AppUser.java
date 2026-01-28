package com.ruoyi.app.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.Version;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 用户对象 app_user
 *
 * @author ruoyi
 * @date 2025-04-17
 */
@Data
public class AppUser extends MyDomain {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(type = IdType.AUTO)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private String id;

    /**
     * 小程序id
     */
    @Excel(name = "appId")
    private String appId;

    /**
     * 用户id
     */
    @Excel(name = "userId")
    private String userId;

    /**
     * 用户id
     */
    @Excel(name = "openid")
    private String openid;

    /**
     * 手机号
     */
    @Excel(name = "手机号")
    private String phone;

    /**
     * 登录方式
     */
    @Excel(name = "登录方式")
    private String loginType;

    /**
     * 头像
     */
    @Excel(name = "头像")
    private String img;

    /**
     * 昵称
     */
    @Excel(name = "昵称")
    private String userName;

    /**
     * 余额
     */
    @Excel(name = "余额")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal balance;

//    /**
//     * 累计提现
//     */
//    @Excel(name = "累计提现")
//    @JsonFormat(shape = JsonFormat.Shape.STRING)
//    private BigDecimal accumulatedWithdrawal;

    /**
     * 高佣任务完成数
     */
    @Excel(name = "高佣任务完成数")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long highCommissionTask;

    /**
     * 支付宝登录号
     */
    @Excel(name = "支付宝登录号")
    private String alipayLogonId;

    /**
     * 真实姓名
     */
    @Excel(name = "真实姓名")
    private String realName;

    /**
     * 会员状态
     */
    @Excel(name = "会员状态")
    private String vipStatus;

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
