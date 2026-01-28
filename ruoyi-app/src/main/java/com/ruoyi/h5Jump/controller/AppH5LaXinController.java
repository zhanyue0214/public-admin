package com.ruoyi.h5Jump.controller;

import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.h5Jump.domain.AppH5LaXin;
import com.ruoyi.h5Jump.service.IAppH5LaXinService;
import com.ruoyi.h5Jump.vio.h5LaXin.AppH5LaXinAddVio;
import com.ruoyi.h5Jump.vio.h5LaXin.AppH5LaXinEditVio;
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
 * H5落地页Controller
 *
 * @author ruoyi
 * @date 2025-11-09
 */
@RestController
@RequestMapping("/h5Jump/h5LaXin")
public class AppH5LaXinController extends BaseController {
    @Autowired
    private IAppH5LaXinService appH5LaXinService;

    /**
     * 查询H5落地页列表
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5LaXin:list')")
    @GetMapping("/list")
    public TableDataInfo list(AppH5LaXin appH5LaXin) {
        startPage();
        List<AppH5LaXin> list = appH5LaXinService.selectAppH5LaXinList(appH5LaXin);
        return getDataTable(list);
    }

    /**
     * 导出H5落地页列表
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5LaXin:export')")
    @Log(title = "H5落地页", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AppH5LaXin appH5LaXin) {
        List<AppH5LaXin> list = appH5LaXinService.selectAppH5LaXinList(appH5LaXin);
        ExcelUtil<AppH5LaXin> util = new ExcelUtil<AppH5LaXin>(AppH5LaXin.class);
        util.exportExcel(response, list, "H5落地页数据");
    }

    /**
     * 获取H5落地页详细信息
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5LaXin:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(appH5LaXinService.selectAppH5LaXinById(id));
    }

    /**
     * 新增H5落地页
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5LaXin:add')")
    @Log(title = "H5落地页", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated AppH5LaXinAddVio vio) {
        return toAjax(appH5LaXinService.insertAppH5LaXin(vio));
    }

    /**
     * 修改H5落地页
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5LaXin:edit')")
    @Log(title = "H5落地页", businessType = BusinessType.UPDATE)
    @PostMapping(value = "/edit")
    public AjaxResult edit(@Validated AppH5LaXinEditVio vio) {
        return toAjax(appH5LaXinService.updateAppH5LaXin(vio));
    }

    /**
     * 删除H5落地页
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5LaXin:remove')")
    @Log(title = "H5落地页", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(appH5LaXinService.deleteByIds(ids));
    }


    /**
     * 修改状态
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5LaXin:edit')")
    @Log(title = "H5落地页", businessType = BusinessType.UPDATE)
    @PutMapping("/updateStatus")
    public AjaxResult edit(@RequestBody @Validated UpdateStatusVio vio) {
        return toAjax(appH5LaXinService.updateStatus(vio));
    }

    /**
     * 获取输入栏类型
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5LaXin:query')")
    @GetMapping(value = "/getInputType")
    public AjaxResult getInputType() {
        return success(appH5LaXinService.getInputType());
    }

    /**
     * 获取下拉框列表
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5LaXin:query')")
    @GetMapping(value = "/getSelectList")
    public AjaxResult getSelectList() {
        return success(appH5LaXinService.getSelectList());
    }

}
