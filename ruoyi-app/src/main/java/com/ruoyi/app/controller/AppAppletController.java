package com.ruoyi.app.controller;

import com.ruoyi.app.domain.AppApplet;
import com.ruoyi.app.service.IAppAppletService;
import com.ruoyi.app.vio.applet.AppLetAddVio;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app.vio.applet.AppletUpdateVio;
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
 * 小程序管理Controller
 *
 * @author i
 * @date 2025-09-24
 */
@RestController
@RequestMapping("/app/applet")
public class AppAppletController extends BaseController {
    @Autowired
    private IAppAppletService appAppService;

    /**
     * 查询小程序管理列表
     */
    @PreAuthorize("@ss.hasPermi('app:applet:list')")
    @GetMapping("/list")
    public TableDataInfo list(AppApplet appApp) {
        startPage();
        List<AppApplet> list = appAppService.selectAppAppList(appApp);
        return getDataTable(list);
    }

    /**
     * 导出小程序管理列表
     */
    @PreAuthorize("@ss.hasPermi('app:applet:export')")
    @Log(title = "小程序管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AppApplet appApp) {
        List<AppApplet> list = appAppService.selectAppAppList(appApp);
        ExcelUtil<AppApplet> util = new ExcelUtil<AppApplet>(AppApplet.class);
        util.exportExcel(response, list, "小程序管理数据");
    }

    /**
     * 获取小程序管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('app:applet:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(appAppService.selectAppAppById(id));
    }

    /**
     * 新增小程序管理
     */
    @PreAuthorize("@ss.hasPermi('app:applet:add')")
    @Log(title = "小程序管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated AppLetAddVio vio) {
        return toAjax(appAppService.insertAppApp(vio));
    }

    /**
     * 修改小程序管理
     */
    @PreAuthorize("@ss.hasPermi('app:applet:edit')")
    @Log(title = "小程序管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated AppletUpdateVio vio) {
        return toAjax(appAppService.updateAppApp(vio));
    }

    /**
     * 删除小程序管理
     */
    @PreAuthorize("@ss.hasPermi('app:applet:remove')")
    @Log(title = "小程序管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(appAppService.deleteByIds(ids));
    }

    /**
     * 修改状态
     */
    @PreAuthorize("@ss.hasPermi('app:applet:edit')")
    @Log(title = "小程序管理", businessType = BusinessType.UPDATE)
    @PutMapping("/updateStatus")
    public AjaxResult edit(@RequestBody @Validated UpdateStatusVio vio) {
        return toAjax(appAppService.updateStatus(vio));
    }

    /**
     * 获取所有小程序列表
     */
    @PreAuthorize("@ss.hasPermi('app:applet:query')")
    @GetMapping("/listAllByRedis")
    public AjaxResult listAllByRedis() {
        return success(appAppService.listAllByRedis());
    }

    /**
     * 获取所有证书类型小程序列表
     */
    @PreAuthorize("@ss.hasPermi('app:applet:query')")
    @GetMapping("/listAllCertificate")
    public AjaxResult listAllCertificate() {
        return success(appAppService.listAllCertificate());
    }

    /**
     * 获取小程序模板类型
     */
    @GetMapping("/getAppletModelMes")
    public AjaxResult getAppletModelMes() {
        return success(appAppService.getAppletModelMes());
    }

}
