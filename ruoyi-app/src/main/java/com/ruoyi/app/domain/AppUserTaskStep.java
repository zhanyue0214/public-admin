package com.ruoyi.app.domain;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.Version;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

/**
 * 高佣任务步骤对象 app_user_task_step
 *
 * @author ruoyi
 * @date 2025-10-04
 */
@Data
public class AppUserTaskStep extends MyDomain {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 任务id
     */
    @Excel(name = "任务id")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long taskId;

    /**
     * 排序
     */
    @Excel(name = "排序")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long sort;

    /**
     * 类型
     */
    @Excel(name = "类型")
    private String type;

    /**
     * 步骤说明
     */
    @Excel(name = "步骤说明")
    private String instructions;

    /**
     * 文字内容
     */
    @Excel(name = "文字内容")
    private String text;

    /**
     * 图片
     */
    @Excel(name = "图片")
    private String img;

    /**
     * 版本号
     */
    @Version
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long version;

    /**
     * 删除
     */
    @TableLogic
    private String delFlag;

}
