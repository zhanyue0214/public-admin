package com.ruoyi.app.po.app.userTaskRegistrationMes;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

@Data
public class AppUserTaskRegistrationMesUploadPo {

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 任务id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long taskId;

    /**
     * 任务步骤id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long taskStepId;

    /**
     * 用户提交的文字
     */
    private String textMes;

    /**
     * 用户提交的图片
     */
    private String imgPath;

}
