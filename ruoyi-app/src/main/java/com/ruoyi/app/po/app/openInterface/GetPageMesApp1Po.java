package com.ruoyi.app.po.app.openInterface;

import com.ruoyi.app.po.redis.applet.RedisAppAppletPo;
import com.ruoyi.app.po.redis.carouselChart.RedisCarouselChartPo;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

// 悬赏小程序
@Data
public class GetPageMesApp1Po extends GetPageMesPo{

    /**
     * 轮播图
     */
    private List<RedisCarouselChartPo> carouselChartList;

    private RedisAppAppletPo config;

    /**
     * 客服微信
     */
    private String serviceWeChat;

    /**
     * 任务广告佣金
     */
    private BigDecimal ad5Commission;

}
