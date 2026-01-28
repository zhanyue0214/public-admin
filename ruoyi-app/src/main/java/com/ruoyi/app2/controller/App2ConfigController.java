package com.ruoyi.app2.controller;

import com.ruoyi.app.vio.app2.config.App2ConfigUpdateVio;
import com.ruoyi.app2.service.IApp2ConfigService;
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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 小程序2基础配置Controller
 *
 * @author ruoyi
 * @date 2025-10-22
 */
@RestController
@RequestMapping("/app2/app2Config")
public class App2ConfigController extends BaseController {
    @Autowired
    private IApp2ConfigService app2ConfigService;

    /**
     * 获取基础配置详细信息
     */
    @PreAuthorize("@ss.hasPermi('app2:app2Config:query')")
    @GetMapping
    public AjaxResult getInfo() {
        return success(app2ConfigService.getTbAndSetBackUrl());
    }

    /**
     * 获取基础配置详细信息
     */
    @Anonymous
    @GetMapping("/getByRedis")
    public AjaxResult getByRedis() {
        return success(app2ConfigService.getByRedis());
    }

    /**
     * 修改基础配置
     */
    @PreAuthorize("@ss.hasPermi('app2:app2Config:edit')")
    @Log(title = "基础配置", businessType = BusinessType.UPDATE)
    @PostMapping
    public AjaxResult edit(@Validated App2ConfigUpdateVio vio) {
        return toAjax(app2ConfigService.updateAppConfig(vio));
    }

}
