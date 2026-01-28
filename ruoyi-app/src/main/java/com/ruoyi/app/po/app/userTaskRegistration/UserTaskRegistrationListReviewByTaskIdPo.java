package com.ruoyi.app.po.app.userTaskRegistration;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class UserTaskRegistrationListReviewByTaskIdPo {

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long registrationId;
    private String userName;
    private String userImg;
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private String userId;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date submitTime;
    /**
     * 驳回理由
     */
    private String reasonForRejection;
    /**
     * 驳回截图
     */
    private String reasonForImg;
    List<UserTaskRegistrationListReviewByTaskIdChildrenPo> childrenList;


}
