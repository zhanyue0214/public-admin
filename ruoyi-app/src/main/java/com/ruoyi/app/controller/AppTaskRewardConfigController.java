package com.ruoyi.app.controller;

import com.ruoyi.app.po.redis.taskWardConfig.config.RedisTaskRewardConfigPo;
import com.ruoyi.app.service.IAppTaskRewardConfigService;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 基础配置Controller
 *
 * @author ruoyi
 * @date 2025-04-18
 */
@RestController
@RequestMapping("/app/taskRewardConfig")
public class AppTaskRewardConfigController extends BaseController {
    @Autowired
    private IAppTaskRewardConfigService appTaskRewardConfigService;

    /**
     * 获取基础配置详细信息
     */
    @PreAuthorize("@ss.hasPermi('app:taskRewardConfig:query')")
    @GetMapping
    public AjaxResult getInfo() {
        return success(appTaskRewardConfigService.getTb());
    }

    /**
     * 获取基础配置详细信息
     */
    @Anonymous
    @GetMapping("/getByRedis")
    public AjaxResult getByRedis() {
        return success(appTaskRewardConfigService.getByRedis());
    }

    /**
     * 修改基础配置
     */
    @PreAuthorize("@ss.hasPermi('app:taskRewardConfig:edit')")
    @Log(title = "基础配置", businessType = BusinessType.UPDATE)
    @PostMapping
    public AjaxResult edit(@RequestBody @Validated RedisTaskRewardConfigPo po) {
        return toAjax(appTaskRewardConfigService.updateAppConfig(po));
    }

}
