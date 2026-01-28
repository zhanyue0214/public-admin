package com.ruoyi.app.controller;

import com.ruoyi.app.domain.AppUser;
import com.ruoyi.app.po.app.user.userPageSelectPo;
import com.ruoyi.app.service.IAppUserService;
import com.ruoyi.app.vio.UpdateStatusStrVio;
import com.ruoyi.app.vio.user.UserUpdateVio;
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
 * 用户Controller
 *
 * @author ruoyi
 * @date 2025-04-17
 */
@RestController
@RequestMapping("/app/user")
public class AppUserController extends BaseController {
    @Autowired
    private IAppUserService appUserService;

    /**
     * 查询用户列表
     */
    @PreAuthorize("@ss.hasPermi('app:user:list')")
    @GetMapping("/list")
    public TableDataInfo list(AppUser appUser) {
        startPage();
        List<userPageSelectPo> list = appUserService.selectAppUserList(appUser);
        return getDataTable(list);
    }

    /**
     * 导出用户列表
     */
    @PreAuthorize("@ss.hasPermi('app:user:export')")
    @Log(title = "用户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AppUser appUser) {
        List<userPageSelectPo> list = appUserService.selectAppUserList(appUser);
        ExcelUtil<userPageSelectPo> util = new ExcelUtil<userPageSelectPo>(userPageSelectPo.class);
        util.exportExcel(response, list, "用户数据");
    }

    /**
     * 获取用户详细信息
     */
    @PreAuthorize("@ss.hasPermi('app:user:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id) {
        return success(appUserService.getMesById(id));
    }

//    /**
//     * 新增用户
//     */
//    @PreAuthorize("@ss.hasPermi('app:user:add')")
//    @Log(title = "用户", businessType = BusinessType.INSERT)
//    @PostMapping
//    public AjaxResult add(@RequestBody AppUser appUser) {
//        return toAjax(appUserService.insertAppUser(appUser));
//    }

    /**
     * 修改用户
     */
    @PreAuthorize("@ss.hasPermi('app:user:edit')")
    @Log(title = "用户", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody @Validated UserUpdateVio vio) {
        return toAjax(appUserService.updateAppUser(vio));
    }

    /**
     * 删除用户
     */
    @PreAuthorize("@ss.hasPermi('app:user:remove')")
    @Log(title = "用户", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(appUserService.deleteByIds(ids));
    }


    /**
     * 修改状态
     */
    @PreAuthorize("@ss.hasPermi('app:user:edit')")
    @Log(title = "用户", businessType = BusinessType.UPDATE)
    @PutMapping("/updateStatus")
    public AjaxResult edit(@RequestBody @Validated UpdateStatusStrVio vio) {
        return toAjax(appUserService.updateStatus(vio));
    }

    /**
     * 获取用户余额变更类型
     *
     * @return 用户余额变更类型
     */
    @GetMapping("/getUserAmountTypeMes")
    public AjaxResult getUserAmountTypeMes() {
        return success(this.appUserService.getUserAmountTypeMes());
    }

}
