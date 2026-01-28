package com.ruoyi.app2.service;

import com.ruoyi.app.vio.app.openInterface.GetPageMesVio;
import com.ruoyi.app2.po.app2.App2GetPageMesByRedisPo;

public interface IApp2Service {

    /**
     * 获取页面配置
     *
     * @return 结果
     */
    App2GetPageMesByRedisPo getPageMesByRedis(GetPageMesVio vio);

}
