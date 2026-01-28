package com.ruoyi.app.po.redis.applet;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

@Data
public class RedisListAllAppletPo {

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;
    private String appId;
    private String name;

}
