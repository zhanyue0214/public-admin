package com.ruoyi.app4GameTrial.service;

import com.ruoyi.app4GameTrial.po.user.App4LoginPo;
import com.ruoyi.app4GameTrial.vio.login.App4CacheLoginVio;
import com.ruoyi.app4GameTrial.vio.login.App4LoginVio;

/**
 * 教练申请附件Service接口
 *
 * @author i
 * @date 2024-07-06
 */
public interface IApp4LoginService {

    /**
     * 登录
     */
    App4LoginPo login(App4LoginVio vio);

    /**
     * 缓存登录
     */
    App4LoginPo cacheLogin(App4CacheLoginVio vio);

    /**
     * 注册
     */
    boolean register(App4LoginVio vio);

}
