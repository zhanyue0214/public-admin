package com.ruoyi.app.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson2.JSONObject;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayConfig;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.domain.AlipayFundTransUniTransferModel;
import com.alipay.api.domain.Participant;
import com.alipay.api.internal.util.AlipayEncrypt;
import com.alipay.api.internal.util.AlipaySignature;
import com.alipay.api.request.AlipayFundTransUniTransferRequest;
import com.alipay.api.request.AlipaySystemOauthTokenRequest;
import com.alipay.api.response.AlipayFundTransUniTransferResponse;
import com.alipay.api.response.AlipaySystemOauthTokenResponse;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.ruoyi.app.common.util.PublicUtils;
import com.ruoyi.app.domain.AppApplet;
import com.ruoyi.app.domain.other.MyPaymentRecord;
import com.ruoyi.app.po.app.alipay.AlipayFundTransUniTransferReturnPo;
import com.ruoyi.app.po.app.alipay.AlipayLoginPo;
import com.ruoyi.app.po.redis.config.AppConfigPo;
import com.ruoyi.app.service.IAliPayService;
import com.ruoyi.app.service.IAppAppletService;
import com.ruoyi.app.service.IAppConfigService;
import com.ruoyi.app.service.IAppUserService;
import com.ruoyi.app.vio.app.user.UserRelPhoneNumberVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.vio.login.AppByCodeVio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

/**
 * 业务层处理
 *
 * @author cjx
 * @date 2024-04-18
 */
@Service
class AliPayServiceImpl implements IAliPayService {

    //    @Value("${cjx.is-test}")
//    private Boolean isTest;
    @Autowired
    private IAppAppletService appAppletService;
    @Autowired
    private IAppUserService appUserService;
    @Autowired
    private IAppConfigService appConfigService;

    private final String charset = "UTF-8";
    private final String signType = "RSA2";

    @Override
    public AlipayLoginPo getUserIdByCode(AppByCodeVio vio) {
        String code = vio.getCode();
        String appId = vio.getAppId();
        AppApplet appApplet = this.appAppletService.getByAppIdAndCheckStatus(appId);
        DefaultAlipayClient alipayClient = this.getDefaultAlipayClient(appApplet);
        AlipaySystemOauthTokenRequest request = new AlipaySystemOauthTokenRequest();
        request.setCode(code);
        request.setGrantType("authorization_code");
        AlipayLoginPo po = new AlipayLoginPo();
        po.setAppId(vio.getAppId());
        try {
            //公钥证书请求请求
            AlipaySystemOauthTokenResponse response;
            switch (appApplet.getEncryption()) {
                case AppConst.ENCRYPTION_1:
                    response = alipayClient.execute(request);
                    break;
                case AppConst.ENCRYPTION_2:
                    response = alipayClient.certificateExecute(request);
                    break;
                default:
                    throw new RuntimeException("加密方式有误：" + appApplet.getEncryption());
            }
            if (response.isSuccess()) {
                String openId = response.getOpenId();
                String userId = response.getUserId();
                if (StringUtils.isEmpty(openId) && StringUtils.isEmpty(userId)) {
                    throw new RuntimeException("请联系后台userId与openid都为空");
                }
                String loginType;
                if (!StringUtils.isEmpty(openId)) {
                    loginType = AppConst.APP_USER_LOGIN_TYPE_1;
                } else {
                    loginType = AppConst.APP_USER_LOGIN_TYPE_2;
                }
                po.setLoginType(loginType);
                po.setOpenid(openId);
                po.setUserId(userId);
                return po; // 获取支付宝用户ID
            } else {
                throw new RuntimeException("获取用户id失败：" + response.getSubMsg());
            }
        } catch (Exception e) {
            throw new RuntimeException("获取用户id异常:" + e.getMessage());
        }
    }

    /**
     * 获取DefaultAlipayClient
     * 密钥：https://opendocs.alipay.com/common/055tfz?pathHash=58dd85c3
     * 证书：https://opendocs.alipay.com/common/055cla?pathHash=41f71ca0
     */
    @Override
    public DefaultAlipayClient getDefaultAlipayClient(AppApplet appApplet) {
        try {
            String filePath = RuoYiConfig.getUploadPath();
            AlipayConfig alipayConfig = new AlipayConfig();
            //设置网关地址
            alipayConfig.setServerUrl("https://openapi.alipay.com/gateway.do");
            //设置应用APPID
            alipayConfig.setAppId(appApplet.getAppId());
            //设置应用私钥
            alipayConfig.setPrivateKey(appApplet.getPrivateKey());
            //设置请求格式，固定值json
            alipayConfig.setFormat("json");
            //设置字符集
            alipayConfig.setCharset(charset);
            //设置签名类型
            alipayConfig.setSignType(signType);
            switch (appApplet.getEncryption()) {
                case AppConst.ENCRYPTION_1:
                    // 密钥
                    //设置支付宝公钥
                    alipayConfig.setAlipayPublicKey(appApplet.getAlipayPublicKey());
                    break;
                case AppConst.ENCRYPTION_2:
                    // 证书
                    //设置应用公钥证书路径
                    alipayConfig.setAppCertPath(filePath + PublicUtils.removeStrFileUrl(appApplet.getAppCertPath()));
                    //设置支付宝公钥证书路径
                    alipayConfig.setAlipayPublicCertPath(filePath + PublicUtils.removeStrFileUrl(appApplet.getAlipayCertPath()));
                    //设置支付宝根证书路径    /profile/upload/app/config/appCertPublicKey_2021003148646581_20250311212719A001.crt
                    alipayConfig.setRootCertPath(filePath + PublicUtils.removeStrFileUrl(appApplet.getAlipayRootCertPath()));
                    alipayConfig.setPrivateKey(appApplet.getPrivateKey());
                    break;
                default:
                    throw new RuntimeException("小程序加密方式有误：" + appApplet.getEncryption());
            }
            //构造client
            return new DefaultAlipayClient(alipayConfig);
        } catch (Exception e) {
            throw new RuntimeException("初始化DefaultAlipayClient失败");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AlipayFundTransUniTransferReturnPo alipayFundTransUniTransfer(MyPaymentRecord record, Long appletTbId) {
        AppConfigPo configPo = this.appConfigService.getByRedis();
        AppApplet appApplet = null;
        if (!ObjectUtils.isEmpty(appletTbId)) {
            try {
                appApplet = this.appAppletService.getMesById(appletTbId);
                if (!AppConst.ENCRYPTION_2.equals(appApplet.getEncryption())) {
                    // 非证书加密
                    appApplet = null;
                }
            } catch (Exception ignored) {
            }
        }
        if (ObjectUtils.isEmpty(appApplet)) {
            // 获取失败或者没有指定打款则默认配置打款
            appApplet = this.appAppletService.getMesById(configPo.getAlipayFundTransUniTransferAppletId());
        }
        DefaultAlipayClient alipayClient;
        try {
            alipayClient = this.getDefaultAlipayClient(appApplet);
        } catch (Exception e) {
            throw new RuntimeException("提现失败，请联系后台检查小程序证书信息");
        }
        // 构造请求参数以调用接口
        AlipayFundTransUniTransferRequest request = new AlipayFundTransUniTransferRequest();
        AlipayFundTransUniTransferModel model = new AlipayFundTransUniTransferModel();
        // 设置商家侧唯一订单号
        model.setOutBizNo(String.valueOf(record.getId()));
        // 设置订单总金额
        model.setTransAmount(String.valueOf(record.getAmount()));
        // 设置转账业务的标题
        String orderTitle = record.getAlipayFundTransUniTransferOrderTitle();
        String remark = null;
        if (!StringUtils.isEmpty(orderTitle)) {
            // 指定标题与备注
            remark = configPo.getAlipayFundTransUniTransferRemark();
        }else{
            // 悬赏配置的标题
            orderTitle = configPo.getAlipayFundTransUniTransferOrderTitle();
            if (!StringUtils.isEmpty(configPo.getAlipayFundTransUniTransferRemark())) {
                // 设置业务备注
                remark = configPo.getAlipayFundTransUniTransferRemark();
            }
        }
        model.setOrderTitle(orderTitle);
        model.setRemark(remark);
        // 设置收款方信息
        Participant payeeInfo = new Participant();
        payeeInfo.setIdentityType(record.getIdentityType());
        payeeInfo.setIdentity(record.getIdentity());
        payeeInfo.setName(record.getRealName());
        /**
         * 【描述】参与方真实姓名。如果非空，将校验收款支付宝账号姓名一致性。
         * 当 identity_type=ALIPAY_LOGON_ID 时，本字段必填。若传入该属性，则在支付宝回单中将会显示这个属性。
         */
//        payeeInfo.setName("黄龙国际有限公司");
        model.setPayeeInfo(payeeInfo);
        // 设置转账业务请求的扩展参数
//        model.setBusinessParams("{\"payer_show_name_use_alias\":\"true\"}");
        request.setBizModel(model);
        // 设置描述特定的业务场景
        model.setBizScene("DIRECT_TRANSFER");
        // 设置业务产品码
        model.setProductCode("TRANS_ACCOUNT_NO_PWD");
        try {
            AlipayFundTransUniTransferResponse response = alipayClient.certificateExecute(request);
            AlipayFundTransUniTransferReturnPo returnPo = new AlipayFundTransUniTransferReturnPo();
            returnPo.setIdentityType(record.getIdentityType());
            returnPo.setIdentity(record.getIdentity());
            returnPo.setRealName(record.getRealName());
            returnPo.setSuccess(response.isSuccess());
            returnPo.setResponseCode(response.getCode());
            returnPo.setResponseSubCode(response.getSubCode());
            String responseJsonStr = JSONObject.parseObject(response.getBody()).getString("alipay_fund_trans_uni_transfer_response");
            returnPo.setResponseJson(responseJsonStr);
            returnPo.setResponseSubMes(response.getSubMsg());
            return returnPo;
        } catch (Exception e) {
            throw new RuntimeException("打款失败,请联系后台处理");
        }
    }

    @Override
    public String getPhoneNumber(UserRelPhoneNumberVio vio) {
        AppApplet appApplet = this.appAppletService.getLoginApplet();
        JSONObject jsonObject = this.decryptAes(appApplet, vio.getResponse());
        if (!ObjectUtils.isEmpty(jsonObject)) {
            // 成功
            return jsonObject.getString("mobile");
        } else {
            // 失败
            throw new RuntimeException("关联手机号失败");
        }
    }

    /**
     * aes解密(密钥)
     *
     * @param response 加密内容
     * @return 解密内容
     */
    private JSONObject decryptAes(AppApplet appApplet, String response) {
        Map<String, String> openapiResult = JSON.parseObject(response, new TypeReference<Map<String, String>>() {
        }, Feature.OrderedField);
        String signType = "RSA2";
        String charset = "UTF-8";
        String encryptType = "AES";
        String sign = openapiResult.get("sign");
        String content = openapiResult.get("response");
        //判断是否为加密内容
        boolean isDataEncrypted = !content.startsWith("{");
        boolean signCheckPass = false;
        //2. 验签
        String signContent = content;
        if (isDataEncrypted) {
            signContent = "\"" + signContent + "\"";
        }
        try {
            switch (appApplet.getEncryption()) {
                case AppConst.ENCRYPTION_1:
                    // 密钥
                    String signVeriKey = appApplet.getAlipayPublicKey();
                    signCheckPass = AlipaySignature.rsaCheck(signContent, sign, signVeriKey, charset, signType);
                    break;
                case AppConst.ENCRYPTION_2:
                    // 证书
                    //支付宝公钥证书
                    String filePath = RuoYiConfig.getUploadPath();
                    String alipayPublicCertPath = filePath + PublicUtils.removeStrFileUrl(appApplet.getAlipayCertPath());
                    signCheckPass = AlipaySignature.certVerify(signContent, sign, alipayPublicCertPath, charset, signType);
                    break;
                default:
                    throw new RuntimeException("当前小程序配置有误,请联系后台");
            }
        } catch (AlipayApiException e) {
            // 验签异常, 日志
        }
        if (!signCheckPass) {
            //验签不通过（异常或者报文被篡改），终止流程（不需要做解密）
            throw new RuntimeException("验签失败");
        }
        //3. 解密
        if (isDataEncrypted) {
            try {
                String plainData = AlipayEncrypt.decryptContent(content, encryptType, appApplet.getAes(), charset);
                JSONObject jsonObject = JSONObject.parseObject(plainData);
                if ("10000".equals(jsonObject.getString("code"))) {
                    return jsonObject;
                } else {
                    return null;
                }
            } catch (AlipayApiException e) {
                //解密异常, 记录日志
                throw new RuntimeException("解密异常");
            }
        } else {
            return null;
        }
    }

}
