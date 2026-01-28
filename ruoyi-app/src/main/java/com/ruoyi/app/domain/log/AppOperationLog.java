package com.ruoyi.app.domain.log;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

/**
 * 日志表
 *
 * @author i
 */
@Data
public class AppOperationLog {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;
    /**
     * 功能模块
     */
    private String module;
    /**
     * 操作类型
     */
    private String type;
    /**
     * 描述
     */
    private String description;
    /**
     * 请求参数
     */
    private String reqParam;
    /**
     * 返回参数
     */
    private String resParam;
    /**
     * 操作员id
     */
    private String userId;
    /**
     * 操作方法
     */
    private String method;
    /**
     * 请求URL
     */
    private String uri;
    /**
     * 请求id
     */
    private String ip;
    /**
     * 是否删除
     */
    private String del;

    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 更新时间 */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

}
