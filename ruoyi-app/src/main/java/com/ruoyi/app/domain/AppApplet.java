package com.ruoyi.app.domain;

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

/**
 * 小程序管理对象 app_app
 *
 * @author i
 * @date 2025-09-24
 */
@Data
public class AppApplet extends MyDomain {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @Excel(name = "id")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * appId
     */
    @Excel(name = "appId")
    private String appId;

    /**
     * 名称
     */
    @Excel(name = "名称")
    private String name;

    @Excel(name = "加密方式")
    private String encryption;

    /**
     * 支付宝公钥
     */
    @Excel(name = "'支付宝公钥'")
    private String alipayPublicKey;

    /**
     * 应用私钥
     */
    @Excel(name = "应用私钥")
    private String privateKey;

    /**
     * 应用公钥
     */
    @Excel(name = "应用公钥")
    private String publicKey;

    /** 应用公钥 */
    @Excel(name = "应用公钥")
    private String appCertPath;

    /** 支付宝公钥 */
    @Excel(name = "支付宝公钥")
    private String alipayCertPath;

    /** 支付宝根证书 */
    @Excel(name = "支付宝根证书")
    private String alipayRootCertPath;

    /**
     * aes密钥
     */
    @Excel(name = "aes密钥")
    private String aes;

    /**
     * 小程序内容模板
     */
    @Excel(name = "小程序内容模板")
    private String modelType;

    /**
     * 图文广告
     */
    @Excel(name = "图文广告")
    private String ad1SpaceCode;

    /**
     * 广告开关
     */
    @Excel(name = "广告开关")
    private String ad1Status;

    /**
     * 信息流广告
     */
    @Excel(name = "信息流广告")
    private String ad2SpaceCode;

    /**
     * 广告开关
     */
    @Excel(name = "广告开关")
    private String ad2Status;

    /**
     * 全屏广告
     */
    @Excel(name = "全屏广告")
    private String ad3SpaceCode;

    /**
     * 广告开关
     */
    @Excel(name = "广告开关")
    private String ad3Status;

    /**
     * 激励广告
     */
    @Excel(name = "激励广告")
    private String ad4SpaceCode;

    /**
     * 广告开关
     */
    @Excel(name = "广告开关")
    private String ad4Status;

    /**
     * 任务广告
     */
    @Excel(name = "任务广告")
    private String ad5SpaceCode;

    /**
     * 广告开关
     */
    @Excel(name = "广告开关")
    private String ad5Status;

    /**
     * 广告任务不展示的taskCategory
     */
    @Excel(name = "广告任务不展示的taskCategory")
    private String ad5NotTaskCategory;

    /**
     * 插屏广告
     */
    @Excel(name = "插屏广告")
    private String ad6SpaceCode;

    /**
     * 广告开关
     */
    @Excel(name = "广告开关")
    private String ad6Status;

    /**
     * 不重复任务开关
     */
    @Excel(name = "不重复任务开关")
    private String doNotRepeatTasksStatus;

    /**
     * 个性化开关
     */
    @Excel(name = "个性化开关")
    private String personalizationStatus;
    /**
     * 背景图片
     */
    @Excel(name = "背景图片")
    private String backImg;
    /**
     * 按钮图片
     */
    @Excel(name = "按钮图片")
    private String buttonImg;
    /**
     * 任务背景
     */
    @Excel(name = "任务背景")
    private String taskImg;
    /**
     * 任务按钮图片
     */
    @Excel(name = "任务按钮图片")
    private String taskButtonImg;
    /**
     * 指定打款小程序表id
     */
    @Excel(name = "指定打款小程序表id")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private Long designatedPayment;

    /**
     * 备注
     */
    @Excel(name = "备注")
    private String remark;

    /**
     * 状态
     */
    @Excel(name = "状态")
    private String status;

    /**
     * 删除
     */
    @TableLogic
    private String delFlag;

}
