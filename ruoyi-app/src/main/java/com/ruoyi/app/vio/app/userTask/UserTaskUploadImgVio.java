package com.ruoyi.app.vio.app.userTask;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotNull;

// 上传任务图标
@Data
public class UserTaskUploadImgVio {

    @NotNull(message = "id不能为空")
    private Long id;
    @NotNull(message = "文件不能为空")
    private MultipartFile file;

}
