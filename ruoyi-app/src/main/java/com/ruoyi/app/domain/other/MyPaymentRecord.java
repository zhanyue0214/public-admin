package com.ruoyi.app.domain.other;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class MyPaymentRecord extends MyDomain{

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
     * 关联的变更记录表
     */
    @Excel(name = "关联的变更记录表")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long relBalanceLog;

    /**
     * 打款金额
     */
    @Excel(name = "打款金额")
    private BigDecimal amount;

    /**
     * 标识类型
     */
    @Excel(name = "标识类型")
    private String identityType;

    /**
     * 参与方的标识 ID
     */
    @Excel(name = "参与方的标识 ID")
    private String identity;

    /**
     * 收款真实姓名
     */
    @Excel(name = "收款真实姓名")
    private String realName;

    /**
     * 状态
     */
    @Excel(name = "状态")
    private String status;

    /**
     * 二次校验
     */
    @Excel(name = "二次校验")
    private String secondaryVerificationLabel;

    /**
     * 备注
     */
    @Excel(name = "备注")
    private String remarkMes;

    /**
     * 网关返回码
     */
    @Excel(name = "网关返回码")
    private String responseCode;

    /**
     * 业务返回码
     */
    @Excel(name = "业务返回码")
    private String responseSubCode;

    /**
     * 业务返回码描述
     */
    @Excel(name = "业务返回码描述")
    private String responseSubMes;

    /**
     * 业务返回json
     */
    @Excel(name = "业务返回json")
    private String responseJson;

    /**
     * 支付宝打款标题
     */
    private String alipayFundTransUniTransferOrderTitle;

    /**
     * 支付宝打款备注
     */
    private String alipayFundTransUniTransferRemark;

    /**
     * 删除
     */
    @TableLogic
    private String delFlag;

}
