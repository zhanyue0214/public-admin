package com.ruoyi.app2.po.textScrolling;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

@Data
public class App2TextScrollingListPo {

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 图标
     */
    private String img;

    /**
     * 文字内容
     */
    private String mes;

}
