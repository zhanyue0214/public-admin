package com.ruoyi.app.po.app.userTaskRegistration;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

@Data
public class UserTaskRegistrationListReviewByTaskIdChildrenPo {

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;
    private String instructions;
    private String textMes;
    private String imgPath;


}
