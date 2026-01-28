package com.ruoyi.app.po.app.userTaskRegistration;

import lombok.Data;

@Data
public class UserTaskRegistrationGetCountMapByTaskIdsReturnPo {

    // 任务id
    private Long taskId;
    // 当前效报名数
    private Long count = 0L;
    // 任务完成数
    private Long success = 0L;
    /**
     * 待审核数
     */
    private Long numberPendingReview = 0L;
    /**
     * 待提交数
     */
    private Long numberOfPendingSubmissions = 0L;

}
