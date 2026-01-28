package com.ruoyi.app4GameTrial.controller;

import com.ruoyi.app4GameTrial.domain.App4GameTrialAdType;
import com.ruoyi.app4GameTrial.service.IApp4GameTrialAdTypeService;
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
 * 广告类型Controller
 *
 * @author ruoyi
 * @date 2025-11-16
 */
@RestController
@RequestMapping("/app4GameTrial/app4AdType")
public class App4GameTrialAdTypeController extends BaseController {
    @Autowired
    private IApp4GameTrialAdTypeService app4GameTrialAdTypeService;

    /**
     * 查询广告类型列表
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4AdType:list')")
    @GetMapping("/list")
    public TableDataInfo list(App4GameTrialAdType app4GameTrialAdType) {
        startPage();
        List<App4GameTrialAdType> list = app4GameTrialAdTypeService.selectApp4GameTrialAdTypeList(app4GameTrialAdType);
        return getDataTable(list);
    }

    /**
     * 导出广告类型列表
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4AdType:export')")
    @Log(title = "广告类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, App4GameTrialAdType app4GameTrialAdType) {
        List<App4GameTrialAdType> list = app4GameTrialAdTypeService.selectApp4GameTrialAdTypeList(app4GameTrialAdType);
        ExcelUtil<App4GameTrialAdType> util = new ExcelUtil<App4GameTrialAdType>(App4GameTrialAdType.class);
        util.exportExcel(response, list, "广告类型数据");
    }

    /**
     * 获取广告类型详细信息
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4AdType:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(app4GameTrialAdTypeService.selectApp4GameTrialAdTypeById(id));
    }

    /**
     * 新增广告类型
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4AdType:add')")
    @Log(title = "广告类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody App4GameTrialAdType app4GameTrialAdType) {
        return toAjax(app4GameTrialAdTypeService.insertApp4GameTrialAdType(app4GameTrialAdType));
    }

    /**
     * 修改广告类型
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4AdType:edit')")
    @Log(title = "广告类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody App4GameTrialAdType app4GameTrialAdType) {
        return toAjax(app4GameTrialAdTypeService.updateApp4GameTrialAdType(app4GameTrialAdType));
    }

    /**
     * 删除广告类型
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4AdType:remove')")
    @Log(title = "广告类型", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(app4GameTrialAdTypeService.deleteByIds(ids));
    }

}
