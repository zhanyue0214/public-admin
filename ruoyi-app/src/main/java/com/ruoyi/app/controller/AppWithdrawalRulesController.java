package com.ruoyi.app.controller;

import com.ruoyi.app.domain.AppWithdrawalRules;
import com.ruoyi.app.service.IAppWithdrawalRulesService;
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
 * 提现规则Controller
 *
 * @author ruoyi
 * @date 2025-09-29
 */
@RestController
@RequestMapping("/app/withdrawalRules")
public class AppWithdrawalRulesController extends BaseController {
    @Autowired
    private IAppWithdrawalRulesService appWithdrawalRulesService;

    /**
     * 查询提现规则列表
     */
    @PreAuthorize("@ss.hasPermi('app:withdrawalRules:list')")
    @GetMapping("/list")
    public TableDataInfo list(AppWithdrawalRules appWithdrawalRules) {
        startPage();
        List<AppWithdrawalRules> list = appWithdrawalRulesService.selectAppWithdrawalRulesList(appWithdrawalRules);
        return getDataTable(list);
    }

    /**
     * 导出提现规则列表
     */
    @PreAuthorize("@ss.hasPermi('app:withdrawalRules:export')")
    @Log(title = "提现规则", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AppWithdrawalRules appWithdrawalRules) {
        List<AppWithdrawalRules> list = appWithdrawalRulesService.selectAppWithdrawalRulesList(appWithdrawalRules);
        ExcelUtil<AppWithdrawalRules> util = new ExcelUtil<AppWithdrawalRules>(AppWithdrawalRules.class);
        util.exportExcel(response, list, "提现规则数据");
    }

    /**
     * 获取提现规则详细信息
     */
    @PreAuthorize("@ss.hasPermi('app:withdrawalRules:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(appWithdrawalRulesService.selectAppWithdrawalRulesById(id));
    }

    /**
     * 新增提现规则
     */
    @PreAuthorize("@ss.hasPermi('app:withdrawalRules:add')")
    @Log(title = "提现规则", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AppWithdrawalRules appWithdrawalRules) {
        return toAjax(appWithdrawalRulesService.insertAppWithdrawalRules(appWithdrawalRules));
    }

    /**
     * 修改提现规则
     */
    @PreAuthorize("@ss.hasPermi('app:withdrawalRules:edit')")
    @Log(title = "提现规则", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AppWithdrawalRules appWithdrawalRules) {
        return toAjax(appWithdrawalRulesService.updateAppWithdrawalRules(appWithdrawalRules));
    }

    /**
     * 删除提现规则
     */
    @PreAuthorize("@ss.hasPermi('app:withdrawalRules:remove')")
    @Log(title = "提现规则", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(appWithdrawalRulesService.deleteByIds(ids));
    }


    /**
     * 修改状态
     */
    @PreAuthorize("@ss.hasPermi('app:withdrawalRules:edit')")
    @Log(title = "提现规则", businessType = BusinessType.UPDATE)
    @PutMapping("/updateStatus")
    public AjaxResult edit(@RequestBody @Validated UpdateStatusVio vio) {
        return toAjax(appWithdrawalRulesService.updateStatus(vio));
    }

}
