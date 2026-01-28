package com.ruoyi.app.controller;

import com.ruoyi.app.domain.AppPaymentRecord;
import com.ruoyi.app.service.IAppPaymentRecordService;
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
 * 打款记录Controller
 *
 * @author ruoyi
 * @date 2025-09-30
 */
@RestController
@RequestMapping("/app/paymentRecord")
public class AppPaymentRecordController extends BaseController {
    @Autowired
    private IAppPaymentRecordService appPaymentRecordService;

    /**
     * 查询打款记录列表
     */
    @PreAuthorize("@ss.hasPermi('app:paymentRecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(AppPaymentRecord appPaymentRecord) {
        startPage();
        List<AppPaymentRecord> list = appPaymentRecordService.selectAppPaymentRecordList(appPaymentRecord);
        return getDataTable(list);
    }

    /**
     * 导出打款记录列表
     */
    @PreAuthorize("@ss.hasPermi('app:paymentRecord:export')")
    @Log(title = "打款记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AppPaymentRecord appPaymentRecord) {
        List<AppPaymentRecord> list = appPaymentRecordService.selectAppPaymentRecordList(appPaymentRecord);
        ExcelUtil<AppPaymentRecord> util = new ExcelUtil<AppPaymentRecord>(AppPaymentRecord.class);
        util.exportExcel(response, list, "打款记录数据");
    }

    /**
     * 获取打款记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('app:paymentRecord:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(appPaymentRecordService.selectAppPaymentRecordById(id));
    }

    /**
     * 新增打款记录
     */
    @PreAuthorize("@ss.hasPermi('app:paymentRecord:add')")
    @Log(title = "打款记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AppPaymentRecord appPaymentRecord) {
        return toAjax(appPaymentRecordService.insertAppPaymentRecord(appPaymentRecord));
    }

    /**
     * 修改打款记录
     */
    @PreAuthorize("@ss.hasPermi('app:paymentRecord:edit')")
    @Log(title = "打款记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AppPaymentRecord appPaymentRecord) {
        return toAjax(appPaymentRecordService.updateAppPaymentRecord(appPaymentRecord));
    }

    /**
     * 删除打款记录
     */
    @PreAuthorize("@ss.hasPermi('app:paymentRecord:remove')")
    @Log(title = "打款记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(appPaymentRecordService.deleteByIds(ids));
    }


    /**
     * 修改状态
     */
    @PreAuthorize("@ss.hasPermi('app:paymentRecord:edit')")
    @Log(title = "打款记录", businessType = BusinessType.UPDATE)
    @PutMapping("/updateStatus")
    public AjaxResult edit(@RequestBody @Validated UpdateStatusVio vio) {
        return toAjax(appPaymentRecordService.updateStatus(vio));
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
        return toAjax(appPaymentRecordService.updateSecondaryVerificationLabel(vio));
    }

}
