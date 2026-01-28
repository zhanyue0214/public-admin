package com.ruoyi.app.controller;

import com.ruoyi.app.domain.AppUserRealName;
import com.ruoyi.app.service.IAppUserRealNameService;
import com.ruoyi.app.vio.GetByIdVio;
import com.ruoyi.app.vio.app.userBalanceLog.UserBalanceLogReviewPassVio;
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
 * @date 2025-10-25
 */
@RestController
@RequestMapping("/app/userRealName")
public class AppUserRealNameController extends BaseController {
    @Autowired
    private IAppUserRealNameService appUserRealNameService;

    /**
     * 查询用户实名列表
     */
    @PreAuthorize("@ss.hasPermi('app:userRealName:list')")
    @GetMapping("/list")
    public TableDataInfo list(AppUserRealName appUserRealName) {
        startPage();
        List<AppUserRealName> list = appUserRealNameService.selectAppUserRealNameList(appUserRealName);
        return getDataTable(list);
    }

    /**
     * 导出用户实名列表
     */
    @PreAuthorize("@ss.hasPermi('app:userRealName:export')")
    @Log(title = "用户实名", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AppUserRealName appUserRealName) {
        List<AppUserRealName> list = appUserRealNameService.selectAppUserRealNameList(appUserRealName);
        ExcelUtil<AppUserRealName> util = new ExcelUtil<AppUserRealName>(AppUserRealName.class);
        util.exportExcel(response, list, "用户实名数据");
    }

    /**
     * 获取用户实名详细信息
     */
    @PreAuthorize("@ss.hasPermi('app:userRealName:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(appUserRealNameService.selectAppUserRealNameById(id));
    }

    /**
     * 新增用户实名
     */
    @PreAuthorize("@ss.hasPermi('app:userRealName:add')")
    @Log(title = "用户实名", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AppUserRealName appUserRealName) {
        return toAjax(appUserRealNameService.insertAppUserRealName(appUserRealName));
    }

    /**
     * 修改用户实名
     */
    @PreAuthorize("@ss.hasPermi('app:userRealName:edit')")
    @Log(title = "用户实名", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AppUserRealName appUserRealName) {
        return toAjax(appUserRealNameService.updateAppUserRealName(appUserRealName));
    }

    /**
     * 删除用户实名
     */
    @PreAuthorize("@ss.hasPermi('app:userRealName:remove')")
    @Log(title = "用户实名", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(appUserRealNameService.deleteByIds(ids));
    }

    /**
     * 审核通过
     *
     * @param vio 审核信息
     * @return 结果
     */
    @PreAuthorize("@ss.hasPermi('app:userBalanceLog:edit')")
    @Log(title = "用户余额变更", businessType = BusinessType.UPDATE)
    @PutMapping("/reviewPass")
    public AjaxResult reviewPass(@RequestBody @Validated GetByIdVio vio) {
        return toAjax(appUserRealNameService.reviewPass(vio));
    }

    /**
     * 审核驳回
     *
     * @param vio 审核信息
     * @return 结果
     */
    @PreAuthorize("@ss.hasPermi('app:userBalanceLog:edit')")
    @Log(title = "用户余额变更", businessType = BusinessType.UPDATE)
    @PutMapping("/reviewReject")
    public AjaxResult reviewReject(@RequestBody @Validated UserBalanceLogReviewPassVio vio) {
        return toAjax(appUserRealNameService.reviewReject(vio));
    }

}
