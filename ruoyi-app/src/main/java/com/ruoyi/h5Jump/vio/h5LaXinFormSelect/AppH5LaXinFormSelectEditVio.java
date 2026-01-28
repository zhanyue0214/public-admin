package com.ruoyi.h5Jump.vio.h5LaXinFormSelect;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class AppH5LaXinFormSelectEditVio extends AppH5LaXinFormSelectAddVio {

    @NotNull(message = "id不能为空")
    private Long id;

}
