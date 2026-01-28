package com.ruoyi.app4GameTrial.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.app.service.IAppTestService;
import com.ruoyi.app4GameTrial.po.callBack.XianWanCallBackPo;
import com.ruoyi.app4GameTrial.service.IApp4CallBackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 轮播图Service业务层处理
 *
 * @author cjx
 * @date 2024-04-18
 */
@Service
public class App4CallBackServiceImpl implements IApp4CallBackService {

    @Autowired
    private IAppTestService appTestService;


    @Override
    public XianWanCallBackPo xianWan(JSONObject jsonObject) {
        System.out.println("======= 开始 =======");
        System.out.println(JSONObject.toJSONString(jsonObject));
        System.out.println("======= 结束 =======");
        this.appTestService.saveMes(jsonObject.toJSONString());
        XianWanCallBackPo po = new XianWanCallBackPo();
        po.setSuccess(1);
        po.setMessage("接收成功");
        return po;
    }
}
