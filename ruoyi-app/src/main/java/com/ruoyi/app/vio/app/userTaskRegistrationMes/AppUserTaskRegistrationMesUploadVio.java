package com.ruoyi.app.vio.app.userTaskRegistrationMes;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotNull;

@Data
public class AppUserTaskRegistrationMesUploadVio {


    private Long id;
    @NotNull(message = "报名表id不能为空")
    private Long registrationId;
    @NotNull(message = "任务步骤id不能为空")
    private Long taskStepId;
    // 附件
    private MultipartFile file;
    // 文字内容
    private String textMes;

}
