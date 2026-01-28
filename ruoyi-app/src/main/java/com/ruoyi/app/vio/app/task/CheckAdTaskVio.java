package com.ruoyi.app.vio.app.task;

import com.ruoyi.common.app.AppConst;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class CheckAdTaskVio {

    /**
     * 任务流水号
     */
    @NotBlank(message = "任务流水号不能为空")
    private String bizId;

    /**
     * 是否为有效任务
     */
    private Boolean isGameTask = AppConst.STATUS_FALSE_B;

}
