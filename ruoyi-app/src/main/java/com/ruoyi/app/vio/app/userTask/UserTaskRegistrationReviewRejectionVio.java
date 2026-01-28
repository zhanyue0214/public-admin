package com.ruoyi.app.vio.app.userTask;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Data
public class UserTaskRegistrationReviewRejectionVio {

    @NotNull(message = "驳回表id不能为空")
    private Long registrationId;
    @NotEmpty(message = "驳回原因不能为空")
    private String text;
    private MultipartFile file;
    private String isComplaint;
    // 是否附带图片
    private Boolean uploadImg;

}
