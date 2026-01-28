package com.ruoyi.app.vio.app.userTaskStep;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class UserTaskSaveTaskStepVio {

    // 步骤id
    private Long stepId;

    @NotNull(message = "关联的任务不能为空")
    private Long taskId;

    @NotBlank(message = "类型不能为空")
    private String type;

    @NotBlank(message = "说明不能为空")
    private String instructions;

    // 文字内容
    private String text;
    // 图片
    private MultipartFile file;
    // 图片是否有更改
    private Boolean imgUpdate;

}
