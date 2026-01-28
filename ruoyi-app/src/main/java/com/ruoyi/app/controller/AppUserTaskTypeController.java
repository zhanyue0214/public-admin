package com.ruoyi.app.controller;

import com.ruoyi.app.domain.AppUserTaskType;
import com.ruoyi.app.service.IAppUserTaskTypeService;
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
 * 任务类型Controller
 *
 * @author ruoyi
 * @date 2025-10-01
 */
@RestController
@RequestMapping("/app/userTaskType")
public class AppUserTaskTypeController extends BaseController {
    @Autowired
    private IAppUserTaskTypeService appTaskTypeService;

    /**
     * 查询任务类型列表
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskType:list')")
    @GetMapping("/list")
    public TableDataInfo list(AppUserTaskType appTaskType) {
        startPage();
        List<AppUserTaskType> list = appTaskTypeService.selectAppTaskTypeList(appTaskType);
        return getDataTable(list);
    }

    /**
     * 导出任务类型列表
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskType:export')")
    @Log(title = "任务类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AppUserTaskType appTaskType) {
        List<AppUserTaskType> list = appTaskTypeService.selectAppTaskTypeList(appTaskType);
        ExcelUtil<AppUserTaskType> util = new ExcelUtil<AppUserTaskType>(AppUserTaskType.class);
        util.exportExcel(response, list, "任务类型数据");
    }

    /**
     * 获取任务类型详细信息
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskType:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(appTaskTypeService.selectAppTaskTypeById(id));
    }

    /**
     * 新增任务类型
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskType:add')")
    @Log(title = "任务类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AppUserTaskType appTaskType) {
        return toAjax(appTaskTypeService.insertAppTaskType(appTaskType));
    }

    /**
     * 修改任务类型
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskType:edit')")
    @Log(title = "任务类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AppUserTaskType appTaskType) {
        return toAjax(appTaskTypeService.updateAppTaskType(appTaskType));
    }

    /**
     * 删除任务类型
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskType:remove')")
    @Log(title = "任务类型", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(appTaskTypeService.deleteByIds(ids));
    }


    /**
     * 修改状态
     */
    @PreAuthorize("@ss.hasPermi('app:userTaskType:edit')")
    @Log(title = "任务类型", businessType = BusinessType.UPDATE)
    @PutMapping("/updateStatus")
    public AjaxResult edit(@RequestBody @Validated UpdateStatusVio vio) {
        return toAjax(appTaskTypeService.updateStatus(vio));
    }

}
