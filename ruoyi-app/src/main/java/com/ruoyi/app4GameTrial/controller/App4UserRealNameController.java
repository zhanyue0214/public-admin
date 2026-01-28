package com.ruoyi.app4GameTrial.controller;

import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.app.vio.app.userBalanceLog.UserBalanceLogReviewPassVio;
import com.ruoyi.app4GameTrial.domain.App4UserRealName;
import com.ruoyi.app4GameTrial.service.IApp4UserRealNameService;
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
 * 用户实名Controller
 *
 * @author ruoyi
 * @date 2025-11-25
 */
@RestController
@RequestMapping("/app4GameTrial/app4UserRealName")
public class App4UserRealNameController extends BaseController {
    @Autowired
    private IApp4UserRealNameService app4UserRealNameService;

    /**
     * 查询用户实名列表
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4UserRealName:list')")
    @GetMapping("/list")
    public TableDataInfo list(App4UserRealName app4UserRealName) {
        startPage();
        List<App4UserRealName> list = app4UserRealNameService.selectApp4UserRealNameList(app4UserRealName);
        return getDataTable(list);
    }

    /**
     * 导出用户实名列表
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4UserRealName:export')")
    @Log(title = "用户实名", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, App4UserRealName app4UserRealName) {
        List<App4UserRealName> list = app4UserRealNameService.selectApp4UserRealNameList(app4UserRealName);
        ExcelUtil<App4UserRealName> util = new ExcelUtil<App4UserRealName>(App4UserRealName.class);
        util.exportExcel(response, list, "用户实名数据");
    }

    /**
     * 获取用户实名详细信息
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4UserRealName:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(app4UserRealNameService.selectApp4UserRealNameById(id));
    }

    /**
     * 新增用户实名
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4UserRealName:add')")
    @Log(title = "用户实名", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody App4UserRealName app4UserRealName) {
        return toAjax(app4UserRealNameService.insertApp4UserRealName(app4UserRealName));
    }

    /**
     * 修改用户实名
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4UserRealName:edit')")
    @Log(title = "用户实名", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody App4UserRealName app4UserRealName) {
        return toAjax(app4UserRealNameService.updateApp4UserRealName(app4UserRealName));
    }

    /**
     * 删除用户实名
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4UserRealName:remove')")
    @Log(title = "用户实名", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(app4UserRealNameService.deleteByIds(ids));
    }

    /**
     * 审核通过
     *
     * @param vio 审核信息
     * @return 结果
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4UserRealName:edit')")
    @Log(title = "用户余额变更", businessType = BusinessType.UPDATE)
    @PutMapping("/reviewPass")
    public AjaxResult reviewPass(@RequestBody @Validated GetByIdVio vio) {
        return toAjax(app4UserRealNameService.reviewPass(vio));
    }

    /**
     * 审核驳回
     *
     * @param vio 审核信息
     * @return 结果
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4UserRealName:edit')")
    @Log(title = "用户余额变更", businessType = BusinessType.UPDATE)
    @PutMapping("/reviewReject")
    public AjaxResult reviewReject(@RequestBody @Validated UserBalanceLogReviewPassVio vio) {
        return toAjax(app4UserRealNameService.reviewReject(vio));
    }
}
