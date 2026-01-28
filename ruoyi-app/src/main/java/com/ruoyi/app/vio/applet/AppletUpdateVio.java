package com.ruoyi.app.vio.applet;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class AppletUpdateVio extends AppLetAddVio{

    @NotNull(message = "id不能为空")
    private Long id;

}
