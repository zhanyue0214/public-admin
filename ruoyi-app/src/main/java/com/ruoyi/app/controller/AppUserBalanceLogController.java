package com.ruoyi.app.controller;

import com.ruoyi.app.domain.AppUserBalanceLog;
import com.ruoyi.app.po.app.userBalanceLog.UserBalanceLogListPo;
import com.ruoyi.app.service.IAppUserBalanceLogService;
import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app.vio.app.userBalanceLog.UserBalanceLogBlockVio;
import com.ruoyi.app.vio.app.userBalanceLog.UserBalanceLogReviewPassVio;
import com.ruoyi.app.vio.userBalanceLog.UserBalanceLogListVio;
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
 * @date 2025-09-28
 */
@RestController
@RequestMapping("/app/userBalanceLog")
public class AppUserBalanceLogController extends BaseController {
    @Autowired
    private IAppUserBalanceLogService appUserBalanceLogService;

    /**
     * 查询用户余额变更列表
     */
    @PreAuthorize("@ss.hasPermi('app:userBalanceLog:list')")
    @GetMapping("/list")
    public TableDataInfo list(UserBalanceLogListVio vio) {
        startPage();
        List<UserBalanceLogListPo> list = appUserBalanceLogService.selectAppUserBalanceLogList(vio);
        return getDataTable(list);
    }

    /**
     * 导出用户余额变更列表
     */
    @PreAuthorize("@ss.hasPermi('app:userBalanceLog:export')")
    @Log(title = "用户余额变更", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UserBalanceLogListVio vio) {
        List<UserBalanceLogListPo> list = appUserBalanceLogService.selectAppUserBalanceLogList(vio);
        ExcelUtil<UserBalanceLogListPo> util = new ExcelUtil<UserBalanceLogListPo>(UserBalanceLogListPo.class);
        util.exportExcel(response, list, "用户余额变更数据");
    }

    /**
     * 获取用户余额变更详细信息
     */
    @PreAuthorize("@ss.hasPermi('app:userBalanceLog:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(appUserBalanceLogService.selectAppUserBalanceLogById(id));
    }

    /**
     * 新增用户余额变更
     */
    @PreAuthorize("@ss.hasPermi('app:userBalanceLog:add')")
    @Log(title = "用户余额变更", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AppUserBalanceLog appUserBalanceLog) {
        return toAjax(appUserBalanceLogService.insertAppUserBalanceLog(appUserBalanceLog));
    }

//    /**
//     * 修改用户余额变更
//     */
//    @PreAuthorize("@ss.hasPermi('app:userBalanceLog:edit')")
//    @Log(title = "用户余额变更", businessType = BusinessType.UPDATE)
//    @PutMapping
//    public AjaxResult edit(@RequestBody AppUserBalanceLog appUserBalanceLog) {
//        return toAjax(appUserBalanceLogService.updateAppUserBalanceLog(appUserBalanceLog));
//    }

    /**
     * 删除用户余额变更
     */
    @PreAuthorize("@ss.hasPermi('app:userBalanceLog:remove')")
    @Log(title = "用户余额变更", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(appUserBalanceLogService.deleteByIds(ids));
    }

    /**
     * 删除用户余额变更
     */
    @PreAuthorize("@ss.hasPermi('app:userBalanceLog:remove')")
    @Log(title = "用户余额变更", businessType = BusinessType.DELETE)
    @DeleteMapping("/delUserBalanceLogAll")
    public AjaxResult delUserBalanceLogAll(@RequestBody UserBalanceLogListVio vio) {
        return toAjax(appUserBalanceLogService.deleteAll(vio));
    }

    /**
     * 审核通过
     *
     * @param vio 审核信息
     * @return 结果
     */
    @PreAuthorize("@ss.hasPermi('app:userBalanceLog:edit')")
    @Log(title = "用户余额变更", businessType = BusinessType.UPDATE)
    @PutMapping("/reviewPass")
    public AjaxResult reviewPass(@RequestBody @Validated GetByIdVio vio) {
        return success(appUserBalanceLogService.reviewPass(vio));
    }

    /**
     * 审核驳回
     *
     * @param vio 审核信息
     * @return 结果
     */
    @PreAuthorize("@ss.hasPermi('app:userBalanceLog:edit')")
    @Log(title = "用户余额变更", businessType = BusinessType.UPDATE)
    @PutMapping("/reviewReject")
    public AjaxResult reviewReject(@RequestBody @Validated UserBalanceLogReviewPassVio vio) {
        return toAjax(appUserBalanceLogService.reviewReject(vio));
    }

    /**
     * 拉黑用户
     */
    @PreAuthorize("@ss.hasPermi('app:userBalanceLog:edit')")
    @Log(title = "用户余额变更-拉黑用户", businessType = BusinessType.UPDATE)
    @PutMapping("/block")
    public AjaxResult block(@RequestBody @Validated UserBalanceLogBlockVio vio) {
        return toAjax(appUserBalanceLogService.block(vio));
    }

    /**
     * 修改二次效验状态
     *
     * @param vio 二次效验
     * @return 结果
     */
    @PreAuthorize("@ss.hasPermi('app:userBalanceLog:edit')")
    @Log(title = "用户余额变更", businessType = BusinessType.UPDATE)
    @PutMapping("/updateSecondaryVerificationLabel")
    public AjaxResult reviewReject(@RequestBody @Validated UpdateStatusVio vio) {
        return toAjax(appUserBalanceLogService.updateSecondaryVerificationLabel(vio));
    }

    /**
     * 获取余额变更状态信息
     *
     * @return 余额变更状态信息
     */
    @GetMapping("/getUserBalanceLogStatusMes")
    public AjaxResult getUserBalanceLogStatusMes() {
        return success(this.appUserBalanceLogService.getUserBalanceLogStatusMes());
    }


}
