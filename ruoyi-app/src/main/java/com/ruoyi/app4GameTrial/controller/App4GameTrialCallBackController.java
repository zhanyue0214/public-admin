package com.ruoyi.app4GameTrial.controller;

import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app4GameTrial.domain.App4GameTrialCallBack;
import com.ruoyi.app4GameTrial.service.IApp4GameTrialCallBackService;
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
 * 闲玩回调Controller
 *
 * @author ruoyi
 * @date 2025-12-12
 */
@RestController
@RequestMapping("/app4GameTrial/app4CallBack")
public class App4GameTrialCallBackController extends BaseController {
    @Autowired
    private IApp4GameTrialCallBackService app4GameTrialCallBackService;

    /**
     * 查询闲玩回调列表
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4CallBack:list')")
    @GetMapping("/list")
    public TableDataInfo list(App4GameTrialCallBack app4GameTrialCallBack) {
        startPage();
        List<App4GameTrialCallBack> list = app4GameTrialCallBackService.selectApp4GameTrialCallBackList(app4GameTrialCallBack);
        return getDataTable(list);
    }

    /**
     * 导出闲玩回调列表
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4CallBack:export')")
    @Log(title = "闲玩回调", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, App4GameTrialCallBack app4GameTrialCallBack) {
        List<App4GameTrialCallBack> list = app4GameTrialCallBackService.selectApp4GameTrialCallBackList(app4GameTrialCallBack);
        ExcelUtil<App4GameTrialCallBack> util = new ExcelUtil<App4GameTrialCallBack>(App4GameTrialCallBack.class);
        util.exportExcel(response, list, "闲玩回调数据");
    }

    /**
     * 获取闲玩回调详细信息
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4CallBack:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(app4GameTrialCallBackService.selectApp4GameTrialCallBackById(id));
    }

    /**
     * 新增闲玩回调
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4CallBack:add')")
    @Log(title = "闲玩回调", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody App4GameTrialCallBack app4GameTrialCallBack) {
        return toAjax(app4GameTrialCallBackService.insertApp4GameTrialCallBack(app4GameTrialCallBack));
    }

    /**
     * 修改闲玩回调
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4CallBack:edit')")
    @Log(title = "闲玩回调", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody App4GameTrialCallBack app4GameTrialCallBack) {
        return toAjax(app4GameTrialCallBackService.updateApp4GameTrialCallBack(app4GameTrialCallBack));
    }

    /**
     * 删除闲玩回调
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4CallBack:remove')")
    @Log(title = "闲玩回调", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(app4GameTrialCallBackService.deleteByIds(ids));
    }


    /**
     * 修改状态
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4CallBack:edit')")
    @Log(title = "闲玩回调", businessType = BusinessType.UPDATE)
    @PutMapping("/updateStatus")
    public AjaxResult edit(@RequestBody @Validated UpdateStatusVio vio) {
        return toAjax(app4GameTrialCallBackService.updateStatus(vio));
    }

}
