package com.ruoyi.app4GameTrial.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.ruoyi.app.domain.AppTest;
import com.ruoyi.app.service.IAppTestService;
import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.app4GameTrial.service.IApp4CallBackService;
import com.ruoyi.app4GameTrial.service.IApp4GameTrialCallBackService;
import com.ruoyi.app4GameTrial.service.IApp4TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * 游戏管理基础配置Service业务层处理
 *
 * @author ruoyi
 * @date 2025-11-13
 */
@Service
public class App4TestServiceImpl implements IApp4TestService {

    @Value("${cjx.is-test}")
    private Boolean isTest;
    @Autowired
    private IAppTestService appTestService;
    @Autowired
    private IApp4CallBackService app4CallBackService;
    @Autowired
    private IApp4GameTrialCallBackService app4GameTrialCallBackService;

    @Override
    public String test1(GetByIdVio vio) {
        if (!isTest) {
            // 非测试环境
            throw new RuntimeException("该接口只能在测试环境中调用");
        }
        Long id = vio.getId();
        if (ObjectUtils.isEmpty(id)) {
            id = 1995329149173133314L;
        }
        AppTest byId = this.appTestService.getById(id);
        String myMes = byId.getMyMes();
        JSONObject jsonObject = JSONObject.parseObject(myMes);
        app4GameTrialCallBackService.callBack(jsonObject);
//        this.app4CallBackService.xianWan(jsonObject);
        return "";
    }

}
