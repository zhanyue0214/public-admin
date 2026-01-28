package com.ruoyi.app.po.redis.taskType;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

@Data
public class RedisTaskTypePo {

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 名称
     */
    private String img;

    /**
     * 名称
     */
    private String name;

    /**
     * 背景颜色
     */
    private String colorBg;

    /**
     * icon
     */
    private String icon;


}
