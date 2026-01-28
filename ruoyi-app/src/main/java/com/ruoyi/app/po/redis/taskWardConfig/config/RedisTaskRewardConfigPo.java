package com.ruoyi.app.po.redis.taskWardConfig.config;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class RedisTaskRewardConfigPo {

    /**
     * 图文广告佣金开关
     */
    private Boolean ad1Status;

    /**
     * 图文广告佣金
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal ad1Commission;

    /**
     * 信息流广告佣金开关
     */
    private Boolean ad2Status;

    /**
     * 信息流广告佣金
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal ad2Commission;

    /**
     * 全屏广告佣金开关
     */
    private Boolean ad3Status;

    /**
     * 全屏广告佣金
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal ad3Commission;

    /**
     * 激励广告佣金开关
     */
    private Boolean ad4Status;

    /**
     * 激励广告佣金
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal ad4Commission;

    /**
     * 任务广告佣金开关
     */
    private Boolean ad5Status;

    /**
     * 任务广告佣金
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal ad5Commission;

    /**
     * 插屏广告佣金开关
     */
    private Boolean ad6Status;

    /**
     * 插屏广告佣金
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal ad6Commission;

}
