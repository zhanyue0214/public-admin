package com.ruoyi.app4GameTrial.controller;

import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app4GameTrial.domain.App4WithdrawalRules;
import com.ruoyi.app4GameTrial.service.IApp4WithdrawalRulesService;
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
 * @date 2025-11-23
 */
@RestController
@RequestMapping("/app4GameTrial/app4WithdrawalRules")
public class App4WithdrawalRulesController extends BaseController {
    @Autowired
    private IApp4WithdrawalRulesService app4WithdrawalRulesService;

    /**
     * 查询提现规则列表
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4WithdrawalRules:list')")
    @GetMapping("/list")
    public TableDataInfo list(App4WithdrawalRules app4WithdrawalRules) {
        startPage();
        List<App4WithdrawalRules> list = app4WithdrawalRulesService.selectApp4WithdrawalRulesList(app4WithdrawalRules);
        return getDataTable(list);
    }

    /**
     * 导出提现规则列表
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4WithdrawalRules:export')")
    @Log(title = "提现规则", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, App4WithdrawalRules app4WithdrawalRules) {
        List<App4WithdrawalRules> list = app4WithdrawalRulesService.selectApp4WithdrawalRulesList(app4WithdrawalRules);
        ExcelUtil<App4WithdrawalRules> util = new ExcelUtil<App4WithdrawalRules>(App4WithdrawalRules.class);
        util.exportExcel(response, list, "提现规则数据");
    }

    /**
     * 获取提现规则详细信息
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4WithdrawalRules:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(app4WithdrawalRulesService.selectApp4WithdrawalRulesById(id));
    }

    /**
     * 新增提现规则
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4WithdrawalRules:add')")
    @Log(title = "提现规则", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody App4WithdrawalRules app4WithdrawalRules) {
        return toAjax(app4WithdrawalRulesService.insertApp4WithdrawalRules(app4WithdrawalRules));
    }

    /**
     * 修改提现规则
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4WithdrawalRules:edit')")
    @Log(title = "提现规则", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody App4WithdrawalRules app4WithdrawalRules) {
        return toAjax(app4WithdrawalRulesService.updateApp4WithdrawalRules(app4WithdrawalRules));
    }

    /**
     * 删除提现规则
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4WithdrawalRules:remove')")
    @Log(title = "提现规则", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(app4WithdrawalRulesService.deleteByIds(ids));
    }


    /**
     * 修改状态
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4WithdrawalRules:edit')")
    @Log(title = "提现规则", businessType = BusinessType.UPDATE)
    @PutMapping("/updateStatus")
    public AjaxResult edit(@RequestBody @Validated UpdateStatusVio vio) {
        return toAjax(app4WithdrawalRulesService.updateStatus(vio));
    }

}
