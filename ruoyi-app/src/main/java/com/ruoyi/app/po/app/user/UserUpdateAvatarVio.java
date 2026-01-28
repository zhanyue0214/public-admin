package com.ruoyi.app.po.app.user;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotNull;

@Data
public class UserUpdateAvatarVio {

    @NotNull(message = "图片不能为空")
    private MultipartFile file;

}
