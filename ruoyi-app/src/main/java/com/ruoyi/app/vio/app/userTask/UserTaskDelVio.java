package com.ruoyi.app.vio.app.userTask;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class UserTaskDelVio {

    @NotNull(message = "任务id不能为空")
    private Long taskId;

    @NotNull(message = "步骤id不能为空")
    private Long stepId;

}
