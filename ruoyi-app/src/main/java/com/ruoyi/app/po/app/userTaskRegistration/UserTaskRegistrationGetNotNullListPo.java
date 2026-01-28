package com.ruoyi.app.po.app.userTaskRegistration;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserTaskRegistrationGetNotNullListPo {

    // 用户表id
    private String userTbId;
    // 报名表id
    private Long registrationId;
    // 任务表id
    private Long taskId;

}
