package com.ruoyi.app.service;

import com.alipay.api.DefaultAlipayClient;
import com.ruoyi.app.domain.AppApplet;
import com.ruoyi.app.domain.AppPaymentRecord;
import com.ruoyi.app.domain.other.MyPaymentRecord;
import com.ruoyi.app.po.app.alipay.AlipayFundTransUniTransferReturnPo;
import com.ruoyi.app.po.app.alipay.AlipayLoginPo;
import com.ruoyi.app.vio.app.user.UserRelPhoneNumberVio;
import com.ruoyi.framework.vio.login.AppByCodeVio;

/**
 * 支付宝登陆Service接口
 *
 * @author i
 * @date 2024-07-06
 */
public interface IAliPayService {

    /**
     * 根据code 获取userId
     * https://opendocs.alipay.com/common/02kkv2
     *
     * @param vio code跟appId
     * @return 用户id
     */
    AlipayLoginPo getUserIdByCode(AppByCodeVio vio);

    /**
     * 获取支付宝客户端
     *
     * @param appApplet 小程序信息
     * @return 支付宝客户端
     */
    DefaultAlipayClient getDefaultAlipayClient(AppApplet appApplet);

    /**
     * alipay.fund.trans.uni.transfer(单笔转账接口)
     * https://opendocs.alipay.com/mini/62987723_alipay.fund.trans.uni.transfer?scene=ca56bca529e64125a2786703c6192d41&pathHash=d9219895
     *
     * @param record     打款记录
     * @param appletTbId 指定打款的小程序表id，为空则默认基础配置打款
     * @return 结果
     */
    AlipayFundTransUniTransferReturnPo alipayFundTransUniTransfer(MyPaymentRecord record, Long appletTbId);

    /**
     * aes解密手机号，获取异常返回null
     *
     * @param vio 用户授权信息
     * @return 手机号
     */
    String getPhoneNumber(UserRelPhoneNumberVio vio);
}
