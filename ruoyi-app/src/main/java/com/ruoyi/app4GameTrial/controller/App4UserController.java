package com.ruoyi.app4GameTrial.controller;

import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app4GameTrial.domain.App4User;
import com.ruoyi.app4GameTrial.service.IApp4UserService;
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
 * @date 2025-11-16
 */
@RestController
@RequestMapping("/app4GameTrial/app4User")
public class App4UserController extends BaseController {
    @Autowired
    private IApp4UserService app4UserService;

    /**
     * 查询用户列表
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4User:list')")
    @GetMapping("/list")
    public TableDataInfo list(App4User app4User) {
        startPage();
        List<App4User> list = app4UserService.selectApp4UserList(app4User);
        return getDataTable(list);
    }

    /**
     * 导出用户列表
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4User:export')")
    @Log(title = "用户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, App4User app4User) {
        List<App4User> list = app4UserService.selectApp4UserList(app4User);
        ExcelUtil<App4User> util = new ExcelUtil<App4User>(App4User.class);
        util.exportExcel(response, list, "用户数据");
    }

    /**
     * 获取用户详细信息
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4User:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id) {
        return success(app4UserService.selectApp4UserById(id));
    }

    /**
     * 新增用户
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4User:add')")
    @Log(title = "用户", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody App4User app4User) {
        return toAjax(app4UserService.insertApp4User(app4User));
    }

    /**
     * 修改用户
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4User:edit')")
    @Log(title = "用户", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody App4User app4User) {
        return toAjax(app4UserService.updateApp4User(app4User));
    }

    /**
     * 删除用户
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4User:remove')")
    @Log(title = "用户", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids) {
        return toAjax(app4UserService.deleteByIds(ids));
    }


    /**
     * 修改状态
     */
    @PreAuthorize("@ss.hasPermi('app4GameTrial:app4User:edit')")
    @Log(title = "用户", businessType = BusinessType.UPDATE)
    @PutMapping("/updateStatus")
    public AjaxResult edit(@RequestBody @Validated UpdateStatusVio vio) {
        return toAjax(app4UserService.updateStatus(vio));
    }

    /**
     * 获取用户余额变更类型
     *
     * @return 用户余额变更类型
     */
    @GetMapping("/getUserAmountTypeMes")
    public AjaxResult getUserAmountTypeMes() {
        return success(this.app4UserService.getUserAmountTypeMes());
    }

}
