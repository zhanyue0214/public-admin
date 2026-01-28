package com.ruoyi.h5Jump.vio.h5LaXinFormSelect;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class AppH5LaXinFormSelectAddVio {

    /**
     * 名称
     */
    @Excel(name = "名称")
    private String name;

    /**
     * 排序
     */
    @Excel(name = "排序")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long sort;

    /**
     * 状态
     */
    @Excel(name = "状态")
    private String status;

    @NotNull(message = "选项值不能为空")
    private List<String> list;

}
