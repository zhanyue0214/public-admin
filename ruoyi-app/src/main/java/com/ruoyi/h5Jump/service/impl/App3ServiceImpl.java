package com.ruoyi.h5Jump.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.h5Jump.po.openInterface.App3GetPageMesByRedisPo;
import com.ruoyi.h5Jump.service.IApp3Service;
import com.ruoyi.h5Jump.service.IAppH5LaXinFormService;
import com.ruoyi.h5Jump.service.IAppH5LaXinFormUserSubmitService;
import com.ruoyi.h5Jump.service.IAppH5LaXinService;
import com.ruoyi.h5Jump.vio.openInterface.App3GetPageMesVio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 小程序2基础配置Service业务层处理
 *
 * @author ruoyi
 * @date 2025-10-22
 */
@Service
public class App3ServiceImpl implements IApp3Service {

    @Autowired
    private IAppH5LaXinService appH5LaXinService;
    @Autowired
    private IAppH5LaXinFormService appH5LaXinFormService;
    @Autowired
    private IAppH5LaXinFormUserSubmitService appH5LaXinFormUserSubmitService;

    @Override
    public App3GetPageMesByRedisPo getPageMesByRedis(App3GetPageMesVio vio) {
        App3GetPageMesByRedisPo pagePo = this.appH5LaXinService.getRedisByUrl(vio.getCode());
        pagePo.setFormList(this.appH5LaXinFormService.getRedisByLaXinId(pagePo.getId()));
        return pagePo;
    }

    @Override
    public boolean submit(JSONObject jsonObject) {
        return appH5LaXinFormUserSubmitService.saveByUserSubmit(jsonObject);
    }


}
