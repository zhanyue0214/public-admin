package com.ruoyi.app4GameTrial.po.quWan.tryApiAdInfo;

import com.alibaba.fastjson2.JSONObject;
import lombok.Data;

import java.util.List;

@Data
public class App4TryApiAdInfoPo {

    /**
     * 状态判断 0：正常 其他错误
     */
    private Integer status;
    /**
     * 闲玩用户ID，vip号
     */
    private Long userId;
    private Integer grade;
    /**
     * 返回广告详情数组
     */
    private JSONObject ADInfo;

    /**
     * 活动数据
     */
    private List<App4TryApiAdInfoActivityListPo> activityList;

}
