package com.ruoyi.h5Jump.vio.openInterface;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class App3GetPageMesVio {

    @NotBlank(message = "参数有误")
    private String code;

}
