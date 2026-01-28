package com.ruoyi.app.controller;

import com.ruoyi.app.domain.AppUserBlacklist;
import com.ruoyi.app.service.IAppUserBlacklistService;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app.vio.app.userBlacklist.AppUserBlacklistAddVio;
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
 * 用户黑名单Controller
 *
 * @author ruoyi
 * @date 2025-11-04
 */
@RestController
@RequestMapping("/app/userBlacklist")
public class AppUserBlacklistController extends BaseController {
    @Autowired
    private IAppUserBlacklistService appUserBlacklistService;

    /**
     * 查询用户黑名单列表
     */
    @PreAuthorize("@ss.hasPermi('app:userBlacklist:list')")
    @GetMapping("/list")
    public TableDataInfo list(AppUserBlacklist appUserBlacklist) {
        startPage();
        List<AppUserBlacklist> list = appUserBlacklistService.selectAppUserBlacklistList(appUserBlacklist);
        return getDataTable(list);
    }

    /**
     * 导出用户黑名单列表
     */
    @PreAuthorize("@ss.hasPermi('app:userBlacklist:export')")
    @Log(title = "用户黑名单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AppUserBlacklist appUserBlacklist) {
        List<AppUserBlacklist> list = appUserBlacklistService.selectAppUserBlacklistList(appUserBlacklist);
        ExcelUtil<AppUserBlacklist> util = new ExcelUtil<AppUserBlacklist>(AppUserBlacklist.class);
        util.exportExcel(response, list, "用户黑名单数据");
    }

    /**
     * 获取用户黑名单详细信息
     */
    @PreAuthorize("@ss.hasPermi('app:userBlacklist:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(appUserBlacklistService.selectAppUserBlacklistById(id));
    }

    /**
     * 新增用户黑名单
     */
    @PreAuthorize("@ss.hasPermi('app:userBlacklist:add')")
    @Log(title = "用户黑名单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody @Validated AppUserBlacklistAddVio vio) {
        return toAjax(appUserBlacklistService.insertAppUserBlacklist(vio));
    }

//    /**
//     * 修改用户黑名单
//     */
//    @PreAuthorize("@ss.hasPermi('app:userBlacklist:edit')")
//    @Log(title = "用户黑名单", businessType = BusinessType.UPDATE)
//    @PutMapping
//    public AjaxResult edit(@RequestBody AppUserBlacklist appUserBlacklist) {
//        return toAjax(appUserBlacklistService.updateAppUserBlacklist(appUserBlacklist));
//    }

    /**
     * 删除用户黑名单
     */
    @PreAuthorize("@ss.hasPermi('app:userBlacklist:remove')")
    @Log(title = "用户黑名单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(appUserBlacklistService.deleteByIds(ids));
    }


    /**
     * 修改状态
     */
    @PreAuthorize("@ss.hasPermi('app:userBlacklist:edit')")
    @Log(title = "用户黑名单", businessType = BusinessType.UPDATE)
    @PutMapping("/updateStatus")
    public AjaxResult edit(@RequestBody @Validated UpdateStatusVio vio) {
        return toAjax(appUserBlacklistService.updateStatus(vio));
    }

}
