package com.ruoyi.h5Jump.po.h5LaXinForm;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.List;

@Data
public class AppH5LaXinFormRedisPo {

    /**
     * 名称
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;
    /**
     * 名称
     */
    private String name;

    /**
     * 类型
     */
    private String valueType;

    /**
     * 必填
     */
    private String notNull;

    /**
     * 选项列表
     */
    List<String> selectList;

}
