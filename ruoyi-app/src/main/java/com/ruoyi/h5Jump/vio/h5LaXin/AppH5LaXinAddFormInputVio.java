package com.ruoyi.h5Jump.vio.h5LaXin;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

@Data
public class AppH5LaXinAddFormInputVio {

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    private String name;

    private String valueType;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long relId;

    private String notNull;

}
