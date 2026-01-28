package com.ruoyi.app.controller;

import com.ruoyi.app.domain.AppAgreement;
import com.ruoyi.app.service.IAppAgreementService;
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
 * 协议管理Controller
 *
 * @author ruoyi
 * @date 2025-10-03
 */
@RestController
@RequestMapping("/app/agreement")
public class AppAgreementController extends BaseController {
    @Autowired
    private IAppAgreementService appAgreementService;

    /**
     * 查询协议管理列表
     */
    @PreAuthorize("@ss.hasPermi('app:agreement:list')")
    @GetMapping("/list")
    public TableDataInfo list(AppAgreement appAgreement) {
        startPage();
        List<AppAgreement> list = appAgreementService.selectAppAgreementList(appAgreement);
        return getDataTable(list);
    }

    /**
     * 导出协议管理列表
     */
    @PreAuthorize("@ss.hasPermi('app:agreement:export')")
    @Log(title = "协议管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AppAgreement appAgreement) {
        List<AppAgreement> list = appAgreementService.selectAppAgreementList(appAgreement);
        ExcelUtil<AppAgreement> util = new ExcelUtil<AppAgreement>(AppAgreement.class);
        util.exportExcel(response, list, "协议管理数据");
    }

    /**
     * 获取协议管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('app:agreement:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(appAgreementService.selectAppAgreementById(id));
    }

    /**
     * 新增协议管理
     */
    @PreAuthorize("@ss.hasPermi('app:agreement:add')")
    @Log(title = "协议管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AppAgreement appAgreement) {
        return toAjax(appAgreementService.insertAppAgreement(appAgreement));
    }

    /**
     * 修改协议管理
     */
    @PreAuthorize("@ss.hasPermi('app:agreement:edit')")
    @Log(title = "协议管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AppAgreement appAgreement) {
        return toAjax(appAgreementService.updateAppAgreement(appAgreement));
    }

    /**
     * 删除协议管理
     */
    @PreAuthorize("@ss.hasPermi('app:agreement:remove')")
    @Log(title = "协议管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(appAgreementService.deleteByIds(ids));
    }


    /**
     * 修改状态
     */
    @PreAuthorize("@ss.hasPermi('app:agreement:edit')")
    @Log(title = "协议管理", businessType = BusinessType.UPDATE)
    @PutMapping("/updateStatus")
    public AjaxResult edit(@RequestBody @Validated UpdateStatusVio vio) {
        return toAjax(appAgreementService.updateStatus(vio));
    }

}
