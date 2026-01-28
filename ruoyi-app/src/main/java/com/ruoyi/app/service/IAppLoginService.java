package com.ruoyi.app.service;

import com.ruoyi.app.po.app.login.UserEncryptionPo;
import com.ruoyi.app.vio.app.login.LoginTestVio;
import com.ruoyi.framework.vio.login.AppByCodeVio;

/**
 * 教练申请附件Service接口
 *
 * @author i
 * @date 2024-07-06
 */
public interface IAppLoginService {

    /**
     * 登录
     */
    UserEncryptionPo aliPay(AppByCodeVio vio);

    /**
     * 登录测试
     */
    UserEncryptionPo aliPayTest(LoginTestVio vio);


}
