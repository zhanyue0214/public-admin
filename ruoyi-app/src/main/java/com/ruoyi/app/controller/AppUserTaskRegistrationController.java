package com.ruoyi.app.controller;

import com.ruoyi.app.domain.AppUserTaskRegistration;
import com.ruoyi.app.service.IAppUserTaskRegistrationService;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 高佣任务报名Controller
 *
 * @author ruoyi
 * @date 2025-10-08
 */
@RestController
@RequestMapping("/app/userTaskRegistration")
public class AppUserTaskRegistrationController extends BaseController {
    @Autowired
    private IAppUserTaskRegistrationService appUserTaskRegistrationService;

    /**
     * 查询高佣任务报名列表
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskRegistration:list')")
    @GetMapping("/list")
    public TableDataInfo list(AppUserTaskRegistration appUserTaskRegistration) {
        startPage();
        List<AppUserTaskRegistration> list = appUserTaskRegistrationService.selectAppUserTaskRegistrationList(appUserTaskRegistration);
        return getDataTable(list);
    }

    /**
     * 导出高佣任务报名列表
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskRegistration:export')")
    @Log(title = "高佣任务报名", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AppUserTaskRegistration appUserTaskRegistration) {
        List<AppUserTaskRegistration> list = appUserTaskRegistrationService.selectAppUserTaskRegistrationList(appUserTaskRegistration);
        ExcelUtil<AppUserTaskRegistration> util = new ExcelUtil<AppUserTaskRegistration>(AppUserTaskRegistration.class);
        util.exportExcel(response, list, "高佣任务报名数据");
    }

    /**
     * 获取高佣任务报名详细信息
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskRegistration:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(appUserTaskRegistrationService.selectAppUserTaskRegistrationById(id));
    }

    /**
     * 新增高佣任务报名
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskRegistration:add')")
    @Log(title = "高佣任务报名", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AppUserTaskRegistration appUserTaskRegistration) {
        return toAjax(appUserTaskRegistrationService.insertAppUserTaskRegistration(appUserTaskRegistration));
    }

    /**
     * 修改高佣任务报名
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskRegistration:edit')")
    @Log(title = "高佣任务报名", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AppUserTaskRegistration appUserTaskRegistration) {
        return toAjax(appUserTaskRegistrationService.updateAppUserTaskRegistration(appUserTaskRegistration));
    }

    /**
     * 删除高佣任务报名
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskRegistration:remove')")
    @Log(title = "高佣任务报名", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(appUserTaskRegistrationService.deleteByIds(ids));
    }


    /**
     * 修改状态
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskRegistration:edit')")
    @Log(title = "高佣任务报名", businessType = BusinessType.UPDATE)
    @PutMapping("/updateStatus")
    public AjaxResult edit(@RequestBody @Validated UpdateStatusVio vio) {
        return toAjax(appUserTaskRegistrationService.updateStatus(vio));
    }

    /**
     * 获取状态列表
     */
    @GetMapping("/getStatusList")
    public AjaxResult getStatusList() {
        return success(appUserTaskRegistrationService.getStatusList());
    }

}
