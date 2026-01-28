package com.ruoyi.h5Jump.service;

import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.h5Jump.po.openInterface.App3GetPageMesByRedisPo;
import com.ruoyi.h5Jump.vio.openInterface.App3GetPageMesVio;

public interface IApp3Service {

    /**
     * 获取页面配置
     *
     * @return 结果
     */
    App3GetPageMesByRedisPo getPageMesByRedis(App3GetPageMesVio vio);

    /**
     * h5落地页表单提交
     *
     * @param jsonObject 表单内容
     * @return 结果
     */
    boolean submit(JSONObject jsonObject);

}
