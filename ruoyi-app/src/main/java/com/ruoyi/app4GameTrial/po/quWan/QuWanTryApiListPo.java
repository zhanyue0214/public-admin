package com.ruoyi.app4GameTrial.po.quWan;

import lombok.Data;

import java.util.List;

@Data
public class QuWanTryApiListPo {

    /**
     * 状态判断 0：正常 其他错误
     */
    private Integer status;
    /**
     * 返回消息
     */
    private String msg;
    /**
     *
     */
    private String info;
    /**
     *
     */
    private Long current_timestamp;
    /**
     * 1 iPhone 2 安卓
     */
    private Integer ptype;
    /**
     * 闲玩id
     */
    private Long userId;
    /**
     * 返回广告列表数组
     */
    private List<QuWanTryApiListItemsPo> items;

}
