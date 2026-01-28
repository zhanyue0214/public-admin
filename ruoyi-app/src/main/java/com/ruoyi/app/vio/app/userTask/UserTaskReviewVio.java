package com.ruoyi.app.vio.app.userTask;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class UserTaskReviewVio {

    @NotNull(message = "任务id不能为空")
    private Long taskId;

    // 审核结果
    @NotNull(message = "审核状态不能为空")
    private Boolean status;

    // 驳回理由
    private String reasonForRejection;


}
