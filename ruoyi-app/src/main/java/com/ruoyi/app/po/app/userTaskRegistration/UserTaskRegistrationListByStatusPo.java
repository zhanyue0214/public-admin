package com.ruoyi.app.po.app.userTaskRegistration;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class UserTaskRegistrationListByStatusPo {

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long taskId;

    // 状态
    private String status;
    private String statusText;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date createTime;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal commission;

    private String img;

    private String projectTitle;

    private String projectName;

    // 任务类型
    private String type;

}
