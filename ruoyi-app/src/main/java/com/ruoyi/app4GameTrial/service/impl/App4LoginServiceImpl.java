package com.ruoyi.app4GameTrial.service.impl;

import com.ruoyi.app4GameTrial.po.user.App4LoginPo;
import com.ruoyi.app4GameTrial.service.IApp4LoginService;
import com.ruoyi.app4GameTrial.service.IApp4UserService;
import com.ruoyi.app4GameTrial.vio.login.App4CacheLoginVio;
import com.ruoyi.app4GameTrial.vio.login.App4LoginVio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 轮播图Service业务层处理
 *
 * @author cjx
 * @date 2024-04-18
 */
@Service
public class App4LoginServiceImpl implements IApp4LoginService {

    @Autowired
    private IApp4UserService app4UserService;

    @Override
    public App4LoginPo login(App4LoginVio vio) {
        return this.app4UserService.loginByPhoneAndPwd(vio.getPhone(), vio.getPwd());
    }

    @Override
    public App4LoginPo cacheLogin(App4CacheLoginVio vio) {
        return this.app4UserService.loginByIdAndCode(vio.getId(), vio.getCode());
    }

    @Override
    public boolean register(App4LoginVio vio) {
        return this.app4UserService.register(vio);
    }

}
