package com.ruoyi.app.vio.app.userTask;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class UserTaskUpdateSortMesVio {

    @NotNull(message = "任务id不能为空")
    private Long taskId;

    @NotNull(message = "步骤id不能为空")
    private Long stepId;

    /**
     * true 上移
     * false 下移
     */
    @NotNull(message = "移动类型不能为空")
    private Boolean moveUp;

}
