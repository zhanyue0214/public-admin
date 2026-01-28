ALTER TABLE `app_payment_record`
    ADD COLUMN `alipay_fund_trans_uni_transfer_order_title` varchar(255) NULL COMMENT '支付宝打款标题' AFTER `response_json`,
    ADD COLUMN `alipay_fund_trans_uni_transfer_remark` varchar(255) NULL COMMENT '支付宝打款备注' AFTER `alipay_fund_trans_uni_transfer_order_title`;

ALTER TABLE `app4_payment_record`
    ADD COLUMN `alipay_fund_trans_uni_transfer_order_title` varchar(255) NULL COMMENT '支付宝打款标题' AFTER `response_json`,
    ADD COLUMN `alipay_fund_trans_uni_transfer_remark` varchar(255) NULL COMMENT '支付宝打款备注' AFTER `alipay_fund_trans_uni_transfer_order_title`;

