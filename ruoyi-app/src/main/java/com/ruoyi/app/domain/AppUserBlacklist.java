package com.ruoyi.app.domain;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.Version;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.app.domain.other.MyDomain;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

/**
 * 用户黑名单对象 app_user_blacklist
 *
 * @author ruoyi
 * @date 2025-11-04
 */
@Data
public class AppUserBlacklist extends MyDomain {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private Long id;

    /**
     * appId
     */
    @Excel(name = "appId")
    private String appId;

    /**
     * 支付宝用户id
     */
    @Excel(name = "支付宝用户id")
    private String userId;

    /**
     * openid
     */
    @Excel(name = "openid")
    private String openid;

    /**
     * 状态
     */
    @Excel(name = "状态")
    private String status;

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
