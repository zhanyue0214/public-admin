package com.ruoyi.app.controller;

import com.ruoyi.app.domain.AppUserTaskRegistrationMes;
import com.ruoyi.app.service.IAppUserTaskRegistrationMesService;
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
 * 高佣任务用户提交内容Controller
 *
 * @author ruoyi
 * @date 2025-10-10
 */
@RestController
@RequestMapping("/app/userTaskRegistrationMes")
public class AppUserTaskRegistrationMesController extends BaseController {
    @Autowired
    private IAppUserTaskRegistrationMesService appUserTaskRegistrationMesService;

    /**
     * 查询高佣任务用户提交内容列表
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskRegistration:list')")
    @GetMapping("/list")
    public TableDataInfo list(AppUserTaskRegistrationMes appUserTaskRegistrationMes) {
        startPage();
        List<AppUserTaskRegistrationMes> list = appUserTaskRegistrationMesService.selectAppUserTaskRegistrationMesList(appUserTaskRegistrationMes);
        return getDataTable(list);
    }

    /**
     * 导出高佣任务用户提交内容列表
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskRegistration:export')")
    @Log(title = "高佣任务用户提交内容", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AppUserTaskRegistrationMes appUserTaskRegistrationMes) {
        List<AppUserTaskRegistrationMes> list = appUserTaskRegistrationMesService.selectAppUserTaskRegistrationMesList(appUserTaskRegistrationMes);
        ExcelUtil<AppUserTaskRegistrationMes> util = new ExcelUtil<AppUserTaskRegistrationMes>(AppUserTaskRegistrationMes.class);
        util.exportExcel(response, list, "高佣任务用户提交内容数据");
    }

    /**
     * 获取高佣任务用户提交内容详细信息
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskRegistration:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(appUserTaskRegistrationMesService.selectAppUserTaskRegistrationMesById(id));
    }

    /**
     * 新增高佣任务用户提交内容
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskRegistration:add')")
    @Log(title = "高佣任务用户提交内容", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AppUserTaskRegistrationMes appUserTaskRegistrationMes) {
        return toAjax(appUserTaskRegistrationMesService.insertAppUserTaskRegistrationMes(appUserTaskRegistrationMes));
    }

    /**
     * 修改高佣任务用户提交内容
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskRegistration:edit')")
    @Log(title = "高佣任务用户提交内容", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AppUserTaskRegistrationMes appUserTaskRegistrationMes) {
        return toAjax(appUserTaskRegistrationMesService.updateAppUserTaskRegistrationMes(appUserTaskRegistrationMes));
    }

    /**
     * 删除高佣任务用户提交内容
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskRegistration:remove')")
    @Log(title = "高佣任务用户提交内容", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(appUserTaskRegistrationMesService.deleteByIds(ids));
    }

}
