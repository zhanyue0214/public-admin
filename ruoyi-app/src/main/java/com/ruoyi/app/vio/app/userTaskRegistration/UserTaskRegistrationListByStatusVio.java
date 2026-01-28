package com.ruoyi.app.vio.app.userTaskRegistration;

import com.ruoyi.app.vio.PageParamVio;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class UserTaskRegistrationListByStatusVio extends PageParamVio {

    @NotBlank(message = "状态不能为空")
    private String status;

    private String userId;

}
