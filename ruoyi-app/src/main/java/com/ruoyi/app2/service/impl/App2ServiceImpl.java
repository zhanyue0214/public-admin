package com.ruoyi.app2.service.impl;

import com.ruoyi.app.po.redis.applet.RedisAppAppletPo;
import com.ruoyi.app.service.IAppAppletService;
import com.ruoyi.app.vio.app.openInterface.GetPageMesVio;
import com.ruoyi.app2.po.app2.App2GetPageMesByRedisPo;
import com.ruoyi.app2.service.IApp2ConfigService;
import com.ruoyi.app2.service.IApp2Service;
import com.ruoyi.app2.service.IApp2TextScrollingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 小程序2基础配置Service业务层处理
 *
 * @author ruoyi
 * @date 2025-10-22
 */
@Service
public class App2ServiceImpl implements IApp2Service {

    @Autowired
    private IApp2ConfigService app2ConfigService;
    @Autowired
    private IApp2TextScrollingService app2TextScrollingService;
    @Autowired
    private IAppAppletService appAppletService;

    @Override
    public App2GetPageMesByRedisPo getPageMesByRedis(GetPageMesVio vio) {
        RedisAppAppletPo appAppletPo = this.appAppletService.getByRedis(vio);
        App2GetPageMesByRedisPo pagePo = new App2GetPageMesByRedisPo();
        pagePo.setTextScrollingList(this.app2TextScrollingService.listByRedis());
        pagePo.setConfigMes(this.app2ConfigService.getAppIndexByRedis());
        pagePo.setAdMes(appAppletPo.getAdMes());
        return pagePo;
    }


}
