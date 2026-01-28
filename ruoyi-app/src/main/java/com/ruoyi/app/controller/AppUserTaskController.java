package com.ruoyi.app.controller;

import com.ruoyi.app.domain.AppUserTask;
import com.ruoyi.app.service.IAppUserTaskService;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app.vio.app.userTask.UserTaskReviewVio;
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
 * 高佣任务Controller
 *
 * @author ruoyi
 * @date 2025-10-04
 */
@RestController
@RequestMapping("/app/userTask")
public class AppUserTaskController extends BaseController {
    @Autowired
    private IAppUserTaskService appUserTaskService;

    /**
     * 查询高佣任务列表
     */
    @PreAuthorize("@ss.hasPermi('app:userTask:list')")
    @GetMapping("/list")
    public TableDataInfo list(AppUserTask appUserTask) {
        startPage();
        List<AppUserTask> list = appUserTaskService.selectAppUserTaskList(appUserTask);
        return getDataTable(list);
    }

    /**
     * 导出高佣任务列表
     */
    @PreAuthorize("@ss.hasPermi('app:userTask:export')")
    @Log(title = "高佣任务", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AppUserTask appUserTask) {
        List<AppUserTask> list = appUserTaskService.selectAppUserTaskList(appUserTask);
        ExcelUtil<AppUserTask> util = new ExcelUtil<AppUserTask>(AppUserTask.class);
        util.exportExcel(response, list, "高佣任务数据");
    }

    /**
     * 获取高佣任务详细信息
     */
    @PreAuthorize("@ss.hasPermi('app:userTask:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(appUserTaskService.selectAppUserTaskById(id));
    }

    /**
     * 新增高佣任务
     */
    @PreAuthorize("@ss.hasPermi('app:userTask:add')")
    @Log(title = "高佣任务", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AppUserTask appUserTask) {
        return toAjax(appUserTaskService.insertAppUserTask(appUserTask));
    }

    /**
     * 修改高佣任务
     */
    @PreAuthorize("@ss.hasPermi('app:userTask:edit')")
    @Log(title = "高佣任务", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AppUserTask appUserTask) {
        return toAjax(appUserTaskService.updateAppUserTask(appUserTask));
    }

    /**
     * 删除高佣任务
     */
    @PreAuthorize("@ss.hasPermi('app:userTask:remove')")
    @Log(title = "高佣任务", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(appUserTaskService.deleteByIds(ids));
    }


    /**
     * 修改状态
     */
    @PreAuthorize("@ss.hasPermi('app:userTask:edit')")
    @Log(title = "高佣任务", businessType = BusinessType.UPDATE)
    @PutMapping("/updateStatus")
    public AjaxResult edit(@RequestBody @Validated UpdateStatusVio vio) {
        return toAjax(appUserTaskService.updateStatus(vio));
    }

    /**
     * 审核
     */
    @PreAuthorize("@ss.hasPermi('app:userTask:edit')")
    @Log(title = "高佣任务", businessType = BusinessType.UPDATE)
    @PutMapping("/review")
    public AjaxResult review(@RequestBody @Validated UserTaskReviewVio vio) {
        return toAjax(appUserTaskService.review(vio));
    }

    @GetMapping("/getStatusList")
    public AjaxResult getStatusList() {
        return success(this.appUserTaskService.getStatusList());
    }

    @GetMapping("/getFrequencyMes")
    public AjaxResult getFrequencyMes() {
        return success(this.appUserTaskService.getFrequencyMes());
    }

}
