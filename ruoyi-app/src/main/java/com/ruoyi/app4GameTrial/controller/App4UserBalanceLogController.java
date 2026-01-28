package com.ruoyi.app4GameTrial.controller;

import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app.vio.app.userBalanceLog.UserBalanceLogReviewPassVio;
import com.ruoyi.app.vio.userBalanceLog.UserBalanceLogListVio;
import com.ruoyi.app4GameTrial.domain.App4UserBalanceLog;
import com.ruoyi.app4GameTrial.service.IApp4UserBalanceLogService;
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
 * 用户余额变更Controller
 *
 * @author ruoyi
 * @date 2025-11-24
 */
@RestController
@RequestMapping("/app4GameTrial/app4UserBalanceLog")
public class App4UserBalanceLogController extends BaseController {
    @Autowired
    private IApp4UserBalanceLogService app4UserBalanceLogService;

    /**
     * 查询用户余额变更列表
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4UserBalanceLog:list')")
    @GetMapping("/list")
    public TableDataInfo list(App4UserBalanceLog app4UserBalanceLog) {
        startPage();
        List<App4UserBalanceLog> list = app4UserBalanceLogService.selectApp4UserBalanceLogList(app4UserBalanceLog);
        return getDataTable(list);
    }

    /**
     * 导出用户余额变更列表
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4UserBalanceLog:export')")
    @Log(title = "用户余额变更", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, App4UserBalanceLog app4UserBalanceLog) {
        List<App4UserBalanceLog> list = app4UserBalanceLogService.selectApp4UserBalanceLogList(app4UserBalanceLog);
        ExcelUtil<App4UserBalanceLog> util = new ExcelUtil<App4UserBalanceLog>(App4UserBalanceLog.class);
        util.exportExcel(response, list, "用户余额变更数据");
    }

    /**
     * 获取用户余额变更详细信息
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4UserBalanceLog:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(app4UserBalanceLogService.selectApp4UserBalanceLogById(id));
    }

    /**
     * 新增用户余额变更
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4UserBalanceLog:add')")
    @Log(title = "用户余额变更", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody App4UserBalanceLog app4UserBalanceLog) {
        return toAjax(app4UserBalanceLogService.insertApp4UserBalanceLog(app4UserBalanceLog));
    }

    /**
     * 修改用户余额变更
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4UserBalanceLog:edit')")
    @Log(title = "用户余额变更", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody App4UserBalanceLog app4UserBalanceLog) {
        return toAjax(app4UserBalanceLogService.updateApp4UserBalanceLog(app4UserBalanceLog));
    }

    /**
     * 删除用户余额变更
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4UserBalanceLog:remove')")
    @Log(title = "用户余额变更", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(app4UserBalanceLogService.deleteByIds(ids));
    }

    /**
     * 删除用户余额变更
     */
    @PreAuthorize("@ss.hasPermi('app:userBalanceLog:remove')")
    @Log(title = "用户余额变更", businessType = BusinessType.DELETE)
    @DeleteMapping("/delUserBalanceLogAll")
    public AjaxResult delUserBalanceLogAll(@RequestBody UserBalanceLogListVio vio) {
        return toAjax(app4UserBalanceLogService.deleteAll(vio));
    }

    /**
     * 修改状态
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4UserBalanceLog:edit')")
    @Log(title = "用户余额变更", businessType = BusinessType.UPDATE)
    @PutMapping("/updateStatus")
    public AjaxResult edit(@RequestBody @Validated UpdateStatusVio vio) {
        return toAjax(app4UserBalanceLogService.updateStatus(vio));
    }

    /**
     * 审核通过
     *
     * @param vio 审核信息
     * @return 结果
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4UserBalanceLog:edit')")
    @Log(title = "用户余额变更", businessType = BusinessType.UPDATE)
    @PutMapping("/reviewPass")
    public AjaxResult reviewPass(@RequestBody @Validated GetByIdVio vio) {
        return success(app4UserBalanceLogService.reviewPass(vio));
    }

    /**
     * 审核驳回
     *
     * @param vio 审核信息
     * @return 结果
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4UserBalanceLog:edit')")
    @Log(title = "用户余额变更", businessType = BusinessType.UPDATE)
    @PutMapping("/reviewReject")
    public AjaxResult reviewReject(@RequestBody @Validated UserBalanceLogReviewPassVio vio) {
        return toAjax(app4UserBalanceLogService.reviewReject(vio));
    }

    /**
     * 获取余额变更状态信息
     *
     * @return 余额变更状态信息
     */
    @GetMapping("/getUserBalanceLogStatusMes")
    public AjaxResult getUserBalanceLogStatusMes() {
        return success(this.app4UserBalanceLogService.getUserBalanceLogStatusMes());
    }


}
