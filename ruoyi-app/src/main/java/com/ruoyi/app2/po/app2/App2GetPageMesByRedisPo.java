package com.ruoyi.app2.po.app2;

import com.ruoyi.app.po.redis.applet.RedisAppAppletAdPo;
import com.ruoyi.app2.po.config.App2ConfigIndexPo;
import com.ruoyi.app2.po.textScrolling.App2TextScrollingListPo;
import lombok.Data;

import java.util.List;

@Data
public class App2GetPageMesByRedisPo {

    /**
     * 基础配置信息
     */
    private App2ConfigIndexPo configMes;

    /**
     * 文字滚动列表
     */
    private List<App2TextScrollingListPo> textScrollingList;

    /**
     * 广告配置
     */
    private RedisAppAppletAdPo adMes;

}
