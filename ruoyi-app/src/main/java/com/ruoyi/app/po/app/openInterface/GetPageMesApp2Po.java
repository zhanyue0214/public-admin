package com.ruoyi.app.po.app.openInterface;

import com.ruoyi.app.po.redis.applet.RedisAppAppletAdPo;
import com.ruoyi.app2.po.config.App2ConfigIndexPo;
import com.ruoyi.app2.po.textScrolling.App2TextScrollingListPo;
import lombok.Data;

import java.util.List;

// 财神小程序
@Data
public class GetPageMesApp2Po extends GetPageMesPo{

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
