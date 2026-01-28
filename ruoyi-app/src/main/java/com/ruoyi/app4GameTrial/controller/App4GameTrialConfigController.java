package com.ruoyi.app4GameTrial.controller;

import com.ruoyi.app4GameTrial.po.config.App4GameTrialConfigPo;
import com.ruoyi.app4GameTrial.service.IApp4GameTrialConfigService;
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
 * 游戏管理基础配置Controller
 *
 * @author ruoyi
 * @date 2025-11-13
 */
@RestController
@RequestMapping("/app4GameTrial/app4Config")
public class App4GameTrialConfigController extends BaseController {
    @Autowired
    private IApp4GameTrialConfigService app4GameTrialConfigService;

    /**
     * 获取游戏管理基础配置详细信息
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4Config:query')")
    @GetMapping
    public AjaxResult getInfo() {
        return success(app4GameTrialConfigService.getTb());
    }

    /**
     * 获取基础配置详细信息
     */
    @Anonymous
    @GetMapping("/getByRedis")
    public AjaxResult getByRedis() {
        return success(app4GameTrialConfigService.getByRedis());
    }

    /**
     * 修改基础配置
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4Config:edit')")
    @Log(title = "基础配置", businessType = BusinessType.UPDATE)
    @PostMapping
    public AjaxResult edit(@RequestBody @Validated App4GameTrialConfigPo po) {
        return toAjax(app4GameTrialConfigService.updateAppConfig(po));
    }

}
