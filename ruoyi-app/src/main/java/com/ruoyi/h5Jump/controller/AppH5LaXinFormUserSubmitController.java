package com.ruoyi.h5Jump.controller;

import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.h5Jump.domain.AppH5LaXinFormUserSubmit;
import com.ruoyi.h5Jump.service.IAppH5LaXinFormUserSubmitService;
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

/**
 * 提交数据Controller
 *
 * @author ruoyi
 * @date 2025-11-09
 */
@RestController
@RequestMapping("/h5Jump/h5LaXinFormUserSubmit")
public class AppH5LaXinFormUserSubmitController extends BaseController {
    @Autowired
    private IAppH5LaXinFormUserSubmitService appH5LaXinFormUserSubmitService;

    /**
     * 查询提交数据列表
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5LaXinFormUserSubmit:list')")
    @GetMapping("/list")
    public AjaxResult list(AppH5LaXinFormUserSubmit appH5LaXinFormUserSubmit) {
        return success(appH5LaXinFormUserSubmitService.selectAppH5LaXinFormUserSubmitList(appH5LaXinFormUserSubmit));
    }

//    /**
//     * 导出提交数据列表
//     */
//    @PreAuthorize("@ss.hasPermi('h5Jump:h5LaXinFormUserSubmit:export')")
//    @Log(title = "提交数据", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(HttpServletResponse response, AppH5LaXinFormUserSubmit appH5LaXinFormUserSubmit) {
//        JSONArray list = appH5LaXinFormUserSubmitService.selectAppH5LaXinFormUserSubmitList(appH5LaXinFormUserSubmit);
//        ExcelUtil<JSONObject> util = new ExcelUtil<JSONObject>(JSONObject.class);
//        util.exportExcel(response, list, "提交数据数据");
//    }

    /**
     * 获取提交数据详细信息
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5LaXinFormUserSubmit:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(appH5LaXinFormUserSubmitService.selectAppH5LaXinFormUserSubmitById(id));
    }

    /**
     * 新增提交数据
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5LaXinFormUserSubmit:add')")
    @Log(title = "提交数据", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AppH5LaXinFormUserSubmit appH5LaXinFormUserSubmit) {
        return toAjax(appH5LaXinFormUserSubmitService.insertAppH5LaXinFormUserSubmit(appH5LaXinFormUserSubmit));
    }

    /**
     * 修改提交数据
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5LaXinFormUserSubmit:edit')")
    @Log(title = "提交数据", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AppH5LaXinFormUserSubmit appH5LaXinFormUserSubmit) {
        return toAjax(appH5LaXinFormUserSubmitService.updateAppH5LaXinFormUserSubmit(appH5LaXinFormUserSubmit));
    }

    /**
     * 删除提交数据
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5LaXinFormUserSubmit:remove')")
    @Log(title = "提交数据", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(appH5LaXinFormUserSubmitService.deleteByIds(ids));
    }

    /**
     * 获取拉新id与名称列表
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5LaXinFormUserSubmit:query')")
    @GetMapping(value = "/getLaXinIdNameList")
    public AjaxResult getLaXinIdNameList() {
        return success(appH5LaXinFormUserSubmitService.getLaXinIdNameList());
    }

    /**
     * 获取拉新id输入栏名称列表
     */
    @PreAuthorize("@ss.hasPermi('h5Jump:h5LaXinFormUserSubmit:query')")
    @GetMapping(value = "/getLaXinFormIdNameList")
    public AjaxResult getLaXinFormIdNameList(@Validated GetByIdVio vio) {
        return success(appH5LaXinFormUserSubmitService.getLaXinFormIdNameList(vio));
    }

}
