package com.ruoyi.app.controller;

import com.ruoyi.app.domain.AppCarouselChart;
import com.ruoyi.app.service.IAppCarouselChartService;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app.vio.carouselChart.CarouselChartAddVio;
import com.ruoyi.app.vio.carouselChart.CarouselChartEditVio;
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
 * 轮播图Controller
 *
 * @author ruoyi
 * @date 2025-09-27
 */
@RestController
@RequestMapping("/app/myCarouselChart")
public class AppCarouselChartController extends BaseController {
    @Autowired
    private IAppCarouselChartService appCarouselChartService;

    /**
     * 查询轮播图列表
     */
    @PreAuthorize("@ss.hasPermi('app:myCarouselChart:list')")
    @GetMapping("/list")
    public TableDataInfo list(AppCarouselChart appCarouselChart) {
        startPage();
        List<AppCarouselChart> list = appCarouselChartService.selectAppCarouselChartList(appCarouselChart);
        return getDataTable(list);
    }

    /**
     * 导出轮播图列表
     */
    @PreAuthorize("@ss.hasPermi('app:myCarouselChart:export')")
    @Log(title = "轮播图", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AppCarouselChart appCarouselChart) {
        List<AppCarouselChart> list = appCarouselChartService.selectAppCarouselChartList(appCarouselChart);
        ExcelUtil<AppCarouselChart> util = new ExcelUtil<AppCarouselChart>(AppCarouselChart.class);
        util.exportExcel(response, list, "轮播图数据");
    }

    /**
     * 获取轮播图详细信息
     */
    @PreAuthorize("@ss.hasPermi('app:myCarouselChart:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(appCarouselChartService.selectAppCarouselChartById(id));
    }

    /**
     * 新增轮播图
     */
    @PreAuthorize("@ss.hasPermi('app:myCarouselChart:add')")
    @Log(title = "轮播图", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated CarouselChartAddVio vio) {
        return toAjax(appCarouselChartService.insertAppCarouselChart(vio));
    }

    /**
     * 修改轮播图
     */
    @PreAuthorize("@ss.hasPermi('app:myCarouselChart:edit')")
    @Log(title = "轮播图", businessType = BusinessType.UPDATE)
    @PostMapping(value = "/edit")
    public AjaxResult edit(@Validated CarouselChartEditVio vio) {
        return toAjax(appCarouselChartService.updateAppCarouselChart(vio));
    }

    /**
     * 删除轮播图
     */
    @PreAuthorize("@ss.hasPermi('app:myCarouselChart:remove')")
    @Log(title = "轮播图", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(appCarouselChartService.deleteByIds(ids));
    }


    /**
     * 修改状态
     */
    @PreAuthorize("@ss.hasPermi('app:myCarouselChart:edit')")
    @Log(title = "轮播图", businessType = BusinessType.UPDATE)
    @PutMapping("/updateStatus")
    public AjaxResult edit(@RequestBody @Validated UpdateStatusVio vio) {
        return toAjax(appCarouselChartService.updateStatus(vio));
    }

}
