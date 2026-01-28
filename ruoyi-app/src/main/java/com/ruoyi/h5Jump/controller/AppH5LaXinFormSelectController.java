package com.ruoyi.h5Jump.controller;

import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.h5Jump.domain.AppH5LaXinFormSelect;
import com.ruoyi.h5Jump.service.IAppH5LaXinFormSelectService;
import com.ruoyi.h5Jump.vio.h5LaXinFormSelect.AppH5LaXinFormSelectAddVio;
import com.ruoyi.h5Jump.vio.h5LaXinFormSelect.AppH5LaXinFormSelectEditVio;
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
 * 下拉选项Controller
 *
 * @author ruoyi
 * @date 2025-11-09
 */
@RestController
@RequestMapping("/h5Jump/h5JumpFormSelect")
public class AppH5LaXinFormSelectController extends BaseController {
    @Autowired
    private IAppH5LaXinFormSelectService appH5LaXinFormSelectService;

    /**
     * 查询下拉选项列表
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5JumpFormSelect:list')")
    @GetMapping("/list")
    public TableDataInfo list(AppH5LaXinFormSelect appH5LaXinFormSelect) {
        startPage();
        List<AppH5LaXinFormSelect> list = appH5LaXinFormSelectService.selectAppH5LaXinFormSelectList(appH5LaXinFormSelect);
        return getDataTable(list);
    }

    /**
     * 导出下拉选项列表
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5JumpFormSelect:export')")
    @Log(title = "下拉选项", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AppH5LaXinFormSelect appH5LaXinFormSelect) {
        List<AppH5LaXinFormSelect> list = appH5LaXinFormSelectService.selectAppH5LaXinFormSelectList(appH5LaXinFormSelect);
        ExcelUtil<AppH5LaXinFormSelect> util = new ExcelUtil<AppH5LaXinFormSelect>(AppH5LaXinFormSelect.class);
        util.exportExcel(response, list, "下拉选项数据");
    }

    /**
     * 获取下拉选项详细信息
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5JumpFormSelect:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(appH5LaXinFormSelectService.selectAppH5LaXinFormSelectById(id));
    }

    /**
     * 新增下拉选项
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5JumpFormSelect:add')")
    @Log(title = "下拉选项", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AppH5LaXinFormSelectAddVio vio) {
        return toAjax(appH5LaXinFormSelectService.insertAppH5LaXinFormSelect(vio));
    }

    /**
     * 修改下拉选项
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5JumpFormSelect:edit')")
    @Log(title = "下拉选项", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AppH5LaXinFormSelectEditVio vio) {
        return toAjax(appH5LaXinFormSelectService.updateAppH5LaXinFormSelect(vio));
    }

    /**
     * 删除下拉选项
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5JumpFormSelect:remove')")
    @Log(title = "下拉选项", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(appH5LaXinFormSelectService.deleteByIds(ids));
    }


    /**
     * 修改状态
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5JumpFormSelect:edit')")
    @Log(title = "下拉选项", businessType = BusinessType.UPDATE)
    @PutMapping("/updateStatus")
    public AjaxResult edit(@RequestBody @Validated UpdateStatusVio vio) {
        return toAjax(appH5LaXinFormSelectService.updateStatus(vio));
    }

}
