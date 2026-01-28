package com.ruoyi.app.domain.log;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

/**
 * 异常表
 *
 * @author i
 */
@Data
public class AppExceptionLog {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;
    /**
     * 请求参数
     */
    private String reqParam;
    /**
     * 异常名称
     */
    private String name;
    /**
     * 异常信息
     */
    private String message;
    /**
     * 操作员id
     */
    private String userId;
    /**
     * 操作方法
     */
    private String method;
    /**
     * 请求URI
     */
    private String uri;
    /**
     * 请求IP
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
