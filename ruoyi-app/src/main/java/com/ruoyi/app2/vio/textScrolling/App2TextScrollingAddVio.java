package com.ruoyi.app2.vio.textScrolling;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotNull;

@Data
public class App2TextScrollingAddVio extends App2TextScrollingVio {

    @NotNull(message = "图片不能为空")
    private MultipartFile imgFile;

}
