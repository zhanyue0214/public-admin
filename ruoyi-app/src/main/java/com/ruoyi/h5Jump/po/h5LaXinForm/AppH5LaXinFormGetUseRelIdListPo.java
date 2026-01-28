package com.ruoyi.h5Jump.po.h5LaXinForm;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

@Data
public class AppH5LaXinFormGetUseRelIdListPo {

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long laXinId;

    private String laXinUrl;

}
