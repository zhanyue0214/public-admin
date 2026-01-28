package com.ruoyi.app4GameTrial.domain;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.Version;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

/**
 * 广告类型对象 app4_game_trial_ad_type
 *
 * @author ruoyi
 * @date 2025-11-16
 */
@Data
public class App4GameTrialAdType extends MyDomain {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * 类型值
     */
    @Excel(name = "类型值")
    private String codeMes;

    /**
     * 名称
     */
    @Excel(name = "名称")
    private String name;

    /**
     * 排序
     */
    @Excel(name = "排序")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long sort;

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
