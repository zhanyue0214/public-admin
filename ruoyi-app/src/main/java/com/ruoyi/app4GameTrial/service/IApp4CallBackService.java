package com.ruoyi.app4GameTrial.service;

import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.app4GameTrial.po.callBack.XianWanCallBackPo;

public interface IApp4CallBackService {

    /**
     * 闲玩
     * https://www.showdoc.com.cn/xianwanv2/3174018654183439
     */
    XianWanCallBackPo xianWan(JSONObject jsonObject);

}
