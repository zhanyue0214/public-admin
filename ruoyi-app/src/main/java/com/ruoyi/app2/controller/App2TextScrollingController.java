package com.ruoyi.app2.controller;

import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app2.domain.App2TextScrolling;
import com.ruoyi.app2.service.IApp2TextScrollingService;
import com.ruoyi.app2.vio.textScrolling.App2TextScrollingAddVio;
import com.ruoyi.app2.vio.textScrolling.App2TextScrollingEditVio;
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
 * 文字滚动Controller
 *
 * @author ruoyi
 * @date 2025-10-22
 */
@RestController
@RequestMapping("/app2/textScrolling")
public class App2TextScrollingController extends BaseController {
    @Autowired
    private IApp2TextScrollingService app2TextScrollingService;

    /**
     * 查询文字滚动列表
     */
    @PreAuthorize("@ss.hasPermi('app2:textScrolling:list')")
    @GetMapping("/list")
    public TableDataInfo list(App2TextScrolling app2TextScrolling) {
        startPage();
        List<App2TextScrolling> list = app2TextScrollingService.selectApp2TextScrollingList(app2TextScrolling);
        return getDataTable(list);
    }

    /**
     * 导出文字滚动列表
     */
    @PreAuthorize("@ss.hasPermi('app2:textScrolling:export')")
    @Log(title = "文字滚动", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, App2TextScrolling app2TextScrolling) {
        List<App2TextScrolling> list = app2TextScrollingService.selectApp2TextScrollingList(app2TextScrolling);
        ExcelUtil<App2TextScrolling> util = new ExcelUtil<App2TextScrolling>(App2TextScrolling.class);
        util.exportExcel(response, list, "文字滚动数据");
    }

    /**
     * 获取文字滚动详细信息
     */
    @PreAuthorize("@ss.hasPermi('app2:textScrolling:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(app2TextScrollingService.getMesByIdAndSetUrl(id));
    }

    /**
     * 新增文字滚动
     */
    @PreAuthorize("@ss.hasPermi('app2:textScrolling:add')")
    @Log(title = "文字滚动", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated App2TextScrollingAddVio vio) {
        return toAjax(app2TextScrollingService.insertApp2TextScrolling(vio));
    }

    /**
     * 修改文字滚动
     */
    @PreAuthorize("@ss.hasPermi('app2:textScrolling:edit')")
    @Log(title = "文字滚动", businessType = BusinessType.UPDATE)
    @PostMapping(value = "/edit")
    public AjaxResult edit(@Validated App2TextScrollingEditVio vio) {
        return toAjax(app2TextScrollingService.updateApp2TextScrolling(vio));
    }

    /**
     * 删除文字滚动
     */
    @PreAuthorize("@ss.hasPermi('app2:textScrolling:remove')")
    @Log(title = "文字滚动", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(app2TextScrollingService.deleteByIds(ids));
    }


    /**
     * 修改状态
     */
    @PreAuthorize("@ss.hasPermi('app2:textScrolling:edit')")
    @Log(title = "文字滚动", businessType = BusinessType.UPDATE)
    @PutMapping("/updateStatus")
    public AjaxResult edit(@RequestBody @Validated UpdateStatusVio vio) {
        return toAjax(app2TextScrollingService.updateStatus(vio));
    }

}
