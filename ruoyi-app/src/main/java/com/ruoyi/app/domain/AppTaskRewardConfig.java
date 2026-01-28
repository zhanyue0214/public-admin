package com.ruoyi.app.domain;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 基础配置对象 app_config
 *
 * @author ruoyi
 * @date 2025-09-27
 */
@Data
public class AppTaskRewardConfig extends MyDomain {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    @Excel(name = "图文广告佣金开关")
    private Boolean ad1Status;

    @Excel(name = "图文广告佣金")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal ad1Commission;

    @Excel(name = "信息流广告佣金开关")
    private Boolean ad2Status;

    @Excel(name = "信息流广告佣金")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal ad2Commission;

    @Excel(name = "全屏广告佣金开关")
    private Boolean ad3Status;

    @Excel(name = "全屏广告佣金")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal ad3Commission;

    @Excel(name = "激励广告佣金开关")
    private Boolean ad4Status;

    @Excel(name = "激励广告佣金")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal ad4Commission;

    @Excel(name = "任务广告佣金开关")
    private Boolean ad5Status;

    @Excel(name = "任务广告佣金")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal ad5Commission;

    @Excel(name = "插屏广告佣金开关")
    private Boolean ad6Status;

    @Excel(name = "插屏广告佣金")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal ad6Commission;

    /**
     * 删除
     */
    @TableLogic
    private String delFlag;

}
