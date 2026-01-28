package com.ruoyi.app.controller;

import com.ruoyi.app.common.note.OperationLog;
import com.ruoyi.app.po.redis.config.AppConfigPo;
import com.ruoyi.app.service.IAppConfigService;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.app.AppConst;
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
@RequestMapping("/app/config")
public class AppConfigController extends BaseController {
    @Autowired
    private IAppConfigService appConfigService;

    /**
     * 获取基础配置详细信息
     */
    @PreAuthorize("@ss.hasPermi('app:config:query')")
    @GetMapping
    public AjaxResult getInfo() {
        return success(appConfigService.getTb());
    }

    /**
     * 获取基础配置详细信息
     */
    @Anonymous
    @GetMapping("/getByRedis")
    public AjaxResult getByRedis() {
        return success(appConfigService.getByRedis());
    }

    /**
     * 修改基础配置
     */
    @PreAuthorize("@ss.hasPermi('app:config:edit')")
    @Log(title = "基础配置", businessType = BusinessType.UPDATE)
    @PostMapping
    public AjaxResult edit(@RequestBody @Validated AppConfigPo po) {
        return toAjax(appConfigService.updateAppConfig(po));
    }

    @GetMapping("/getJumpTypeMes")
    @OperationLog(operationType = AppConst.LOG_TYPE_SELECT, operationDesc = "获取跳转类型列表")
    public AjaxResult getJumpTypeMes() {
        return success(this.appConfigService.getJumpTypeMes());
    }

}
