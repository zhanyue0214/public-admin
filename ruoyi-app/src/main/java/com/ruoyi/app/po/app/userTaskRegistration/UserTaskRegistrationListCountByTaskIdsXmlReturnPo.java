package com.ruoyi.app.po.app.userTaskRegistration;

import lombok.Data;

@Data
public class UserTaskRegistrationListCountByTaskIdsXmlReturnPo {

    // 任务id
    private Long taskId;
    // 总有效报名数
    private String status;
    // 任务完成数
    private Long count;

}
