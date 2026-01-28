package com.ruoyi.app4GameTrial.po.quWan.tryApiAdInfo;

import lombok.Data;

import java.util.List;

@Data
public class App4TryApiAdInfoActivityListPo {

    /**
     * 活动id
     */
    private String actid;
    /**
     * 广告编号
     */
    private String adid;
    /**
     * 活动名称
     */
    private String aname;
    /**
     * 活动时间
     */
    private String dlevel;
    /**
     * 活动时间
     */
    private String etime;
    /**
     * 简介
     */
    private String intro;
    /**
     * 活动排序号
     */
    private String orderindex;
    /**
     * 奖励人数
     */
    private String pcount;
    /**
     * 活动状态
     */
    private String status;
    /**
     * 当前用户排名
     */
    private String userrank;
    /**
     * 待奖励记录
     */
    private List<App4TryApiAdInfoActivityListAwardrecordPo> awardrecord;

}
