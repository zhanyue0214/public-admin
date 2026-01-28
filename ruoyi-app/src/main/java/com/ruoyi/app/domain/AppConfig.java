package com.ruoyi.app.domain;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 基础配置对象 app_config
 *
 * @author ruoyi
 * @date 2025-09-27
 */
@Data
public class AppConfig extends MyDomain {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 后台地址
     */
    @Excel(name = "后台地址")
    private String backUrl;

    /**
     * 客服微信
     */
    @Excel(name = "客服微信")
    private String serviceWeChat;

    /**
     * 提现需审核最小金额
     */
    @Excel(name = "提现需审核最小金额")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal withdrawalReviewAmount;

    /**
     * 高佣任务是否审核
     */
    @Excel(name = "高佣任务是否审核")
    private String userTaskReviewStatus;

    /**
     * 支付宝打款状态
     */
    @Excel(name = "支付宝打款状态")
    private String alipayFundTransUniTransferStatus;

    /**
     * 支付宝打款小程序表id
     */
    @Excel(name = "支付宝打款小程序表id")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long alipayFundTransUniTransferAppletId;

    /**
     * 支付宝打款标题
     */
    @Excel(name = "支付宝打款标题")
    private String alipayFundTransUniTransferOrderTitle;

    /**
     * 支付宝打款备注
     */
    @Excel(name = "支付宝打款备注")
    private String alipayFundTransUniTransferRemark;

    /**
     * 删除
     */
    @TableLogic
    private String delFlag;

}
