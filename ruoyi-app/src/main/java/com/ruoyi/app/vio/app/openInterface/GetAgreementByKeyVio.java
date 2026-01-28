package com.ruoyi.app.vio.app.openInterface;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class GetAgreementByKeyVio {

    @NotBlank(message = "参数不完整")
    private String key;

}
