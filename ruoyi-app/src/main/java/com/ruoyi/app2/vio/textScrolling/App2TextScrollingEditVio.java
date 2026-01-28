package com.ruoyi.app2.vio.textScrolling;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotNull;

/**
 * @author i
 */
@Data
public class App2TextScrollingEditVio extends App2TextScrollingVio {

    @NotNull(message = "id不能为空")
    private Long id;

    private MultipartFile imgFile;

}
