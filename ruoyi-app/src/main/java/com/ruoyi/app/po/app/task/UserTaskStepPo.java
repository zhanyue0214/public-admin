package com.ruoyi.app.po.app.task;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

/**
 * 任务步骤
 */
@Data
public class UserTaskStepPo {

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 任务id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long taskId;

    /**
     * 用户提交内容表id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long mesId;

    /**
     * 排序
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long sort;

    /**
     * 类型
     */
    private String type;

    /**
     * 步骤说明
     */
    private String instructions;

    /**
     * 文字内容
     */
    private String text;

    /**
     * 图片
     */
    private String img;

    /**
     * 用户上传的图片
     */
    private String imgUserPath;

    /**
     * 图片
     */
    private Boolean notNullText;
    private Boolean notNullImg;

}
