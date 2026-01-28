package com.ruoyi.h5Jump.po.h5LaXinFormSelect;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class AppH5LaXinFormSelectPo {

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 名称
     */
    private String name;

    /**
     * 排序
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long sort;

    /**
     * 状态
     */
    private String status;

    @NotNull(message = "选项值不能为空")
    private List<String> list;

}
