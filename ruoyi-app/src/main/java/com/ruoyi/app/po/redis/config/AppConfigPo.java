package com.ruoyi.app.po.redis.config;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class AppConfigPo {

    /**
     * 后台地址
     */
    private String backUrl;

    /**
     * 客服微信
     */
    private String serviceWeChat;

    /**
     * 提现需审核最小金额
     */
    private BigDecimal withdrawalReviewAmount;

    /**
     * 高佣任务是否审核
     */
    private String userTaskReviewStatus;

    /**
     * 支付宝打款状态
     */
    @Excel(name = "支付宝打款状态")
    private String alipayFundTransUniTransferStatus;

    /**
     * 支付宝打款小程序表id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long alipayFundTransUniTransferAppletId;

    /**
     * 支付宝打款标题
     */
    private String alipayFundTransUniTransferOrderTitle;

    /**
     * 支付宝打款备注
     */
    private String alipayFundTransUniTransferRemark;

}
