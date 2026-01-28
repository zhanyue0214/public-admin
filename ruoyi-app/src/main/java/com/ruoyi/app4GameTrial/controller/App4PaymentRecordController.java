package com.ruoyi.app4GameTrial.controller;

import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app4GameTrial.domain.App4PaymentRecord;
import com.ruoyi.app4GameTrial.service.IApp4PaymentRecordService;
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
 * @date 2025-12-14
 */
@RestController
@RequestMapping("/app4GameTrial/app4PaymentRecord")
public class App4PaymentRecordController extends BaseController {
    @Autowired
    private IApp4PaymentRecordService app4PaymentRecordService;

    /**
     * 查询打款记录列表
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4PaymentRecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(App4PaymentRecord app4PaymentRecord) {
        startPage();
        List<App4PaymentRecord> list = app4PaymentRecordService.selectApp4PaymentRecordList(app4PaymentRecord);
        return getDataTable(list);
    }

    /**
     * 导出打款记录列表
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4PaymentRecord:export')")
    @Log(title = "打款记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, App4PaymentRecord app4PaymentRecord) {
        List<App4PaymentRecord> list = app4PaymentRecordService.selectApp4PaymentRecordList(app4PaymentRecord);
        ExcelUtil<App4PaymentRecord> util = new ExcelUtil<App4PaymentRecord>(App4PaymentRecord.class);
        util.exportExcel(response, list, "打款记录数据");
    }

    /**
     * 获取打款记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4PaymentRecord:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(app4PaymentRecordService.selectApp4PaymentRecordById(id));
    }

    /**
     * 新增打款记录
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4PaymentRecord:add')")
    @Log(title = "打款记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody App4PaymentRecord app4PaymentRecord) {
        return toAjax(app4PaymentRecordService.insertApp4PaymentRecord(app4PaymentRecord));
    }

    /**
     * 修改打款记录
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4PaymentRecord:edit')")
    @Log(title = "打款记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody App4PaymentRecord app4PaymentRecord) {
        return toAjax(app4PaymentRecordService.updateApp4PaymentRecord(app4PaymentRecord));
    }

    /**
     * 删除打款记录
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4PaymentRecord:remove')")
    @Log(title = "打款记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(app4PaymentRecordService.deleteByIds(ids));
    }


    /**
     * 修改状态
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4PaymentRecord:edit')")
    @Log(title = "打款记录", businessType = BusinessType.UPDATE)
    @PutMapping("/updateStatus")
    public AjaxResult edit(@RequestBody @Validated UpdateStatusVio vio) {
        return toAjax(app4PaymentRecordService.updateStatus(vio));
    }

}
