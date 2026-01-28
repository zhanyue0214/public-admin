package com.ruoyi.app.service.impl;

import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.ruoyi.app.po.app.alipay.AlipayLoginPo;
import com.ruoyi.app.po.app.login.UserEncryptionPo;
import com.ruoyi.app.service.IAliPayService;
import com.ruoyi.app.service.IAppLoginService;
import com.ruoyi.app.service.IAppUserService;
import com.ruoyi.app.vio.app.login.LoginTestVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.vio.login.AppByCodeVio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * 轮播图Service业务层处理
 *
 * @author cjx
 * @date 2024-04-18
 */
@Service
public class AppLoginServiceImpl implements IAppLoginService {

    @Value("${cjx.is-test}")
    private Boolean isTest;
    @Resource
    private IAliPayService appAliService;
    @Autowired
    private IAppUserService appUserService;

    @Override
    public UserEncryptionPo aliPay(AppByCodeVio vio) {
        AlipayLoginPo loginPo = this.appAliService.getUserIdByCode(vio);
        if (ObjectUtils.isEmpty(loginPo)) {
            throw new RuntimeException("自动登录失败");
        }
        return this.appUserService.loginByLoginPo(loginPo);
    }

    @Override
    public UserEncryptionPo aliPayTest(LoginTestVio vio) {
        if (!isTest) {
            // 非测试环境
            throw new RuntimeException("该接口只能在测试环境中调用");
        }
        String userId = vio.getUserId();
        String openid = vio.getOpenid();
        if (StringUtils.isEmpty(userId) && StringUtils.isEmpty(openid)) {
            userId = "1";
        }
        AlipayLoginPo loginPo = new AlipayLoginPo();
        loginPo.setUserId(userId);
        loginPo.setOpenid(openid);
        loginPo.setAppId(vio.getAppId());
        if(!StringUtils.isEmpty(openid)){
            loginPo.setLoginType(AppConst.APP_USER_LOGIN_TYPE_1);
        }else{
            loginPo.setLoginType(AppConst.APP_USER_LOGIN_TYPE_2);
        }
//        return this.appUserService.loginByUserId(new LoginByUserIdPo(vio.getAppId(), "2088812328200453"));
        return this.appUserService.loginByLoginPo(loginPo);
    }

}
