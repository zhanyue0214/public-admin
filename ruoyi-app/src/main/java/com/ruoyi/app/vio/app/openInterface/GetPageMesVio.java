package com.ruoyi.app.vio.app.openInterface;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class GetPageMesVio {

    @NotBlank(message = "appId不能为空")
    private String appId;

}
