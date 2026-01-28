package com.ruoyi.app.vio.app2.config;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotEmpty;


@Data
public class App2ConfigUpdateVio {

    @NotEmpty(message = "后台地址不能为空")
    private String backUrl;

    private String showAdIndex;

    private MultipartFile backImgFile;

    private MultipartFile buttonImgFile;

    private MultipartFile taskImgFile;

    private MultipartFile taskButtonImgFile;

    private String realNameVerification;

    private String withdrawalInstructions;

}
