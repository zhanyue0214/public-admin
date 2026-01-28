package com.ruoyi.app.controller;

import com.ruoyi.app.domain.AppUserTaskStep;
import com.ruoyi.app.service.IAppUserTaskStepService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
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
 * 高佣任务步骤Controller
 *
 * @author ruoyi
 * @date 2025-10-04
 */
@RestController
@RequestMapping("/app/userTaskStep")
public class AppUserTaskStepController extends BaseController {
    @Autowired
    private IAppUserTaskStepService appUserTaskStepService;

    /**
     * 查询高佣任务步骤列表
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskStep:list')")
    @GetMapping("/list")
    public TableDataInfo list(AppUserTaskStep appUserTaskStep) {
        startPage();
        List<AppUserTaskStep> list = appUserTaskStepService.selectAppUserTaskStepList(appUserTaskStep);
        return getDataTable(list);
    }

    /**
     * 导出高佣任务步骤列表
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskStep:export')")
    @Log(title = "高佣任务步骤", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AppUserTaskStep appUserTaskStep) {
        List<AppUserTaskStep> list = appUserTaskStepService.selectAppUserTaskStepList(appUserTaskStep);
        ExcelUtil<AppUserTaskStep> util = new ExcelUtil<AppUserTaskStep>(AppUserTaskStep.class);
        util.exportExcel(response, list, "高佣任务步骤数据");
    }

    /**
     * 获取高佣任务步骤详细信息
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskStep:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(appUserTaskStepService.selectAppUserTaskStepById(id));
    }

    /**
     * 新增高佣任务步骤
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskStep:add')")
    @Log(title = "高佣任务步骤", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AppUserTaskStep appUserTaskStep) {
        return toAjax(appUserTaskStepService.insertAppUserTaskStep(appUserTaskStep));
    }

    /**
     * 修改高佣任务步骤
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskStep:edit')")
    @Log(title = "高佣任务步骤", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AppUserTaskStep appUserTaskStep) {
        return toAjax(appUserTaskStepService.updateAppUserTaskStep(appUserTaskStep));
    }

    /**
     * 删除高佣任务步骤
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskStep:remove')")
    @Log(title = "高佣任务步骤", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(appUserTaskStepService.deleteByIds(ids));
    }

}
