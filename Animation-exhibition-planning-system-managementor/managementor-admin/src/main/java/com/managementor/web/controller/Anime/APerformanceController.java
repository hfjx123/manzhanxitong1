package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.APerformance;
import com.managementor.Anime.domain.excel.APerformanceExcel;
import com.managementor.Anime.service.IAPerformanceService;
import com.managementor.common.annotation.Log;
import com.managementor.common.core.controller.BaseController;
import com.managementor.common.core.domain.AjaxResult;
import com.managementor.common.core.page.TableDataInfo;
import com.managementor.common.enums.BusinessType;
import com.managementor.common.utils.poi.ExcelUtil;
import com.managementor.common.utils.easyexcel.EasyExcelUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

/**
 * 表演管理Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/performance")
public class APerformanceController extends BaseController
{
    @Autowired
    private IAPerformanceService aPerformanceService;

    /**
     * 查询表演管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:performance:list')")
    @GetMapping("/list")
    public TableDataInfo list(APerformance aPerformance)
    {
        startPage();
        List<APerformance> list = aPerformanceService.selectAPerformanceList(aPerformance);
        return getDataTable(list);
    }

    /**
     * 导出表演管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:performance:export')")
    @Log(title = "表演管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, APerformance aPerformance)
    {
        List<APerformance> list = aPerformanceService.selectAPerformanceList(aPerformance);
        ExcelUtil<APerformance> util = new ExcelUtil<APerformance>(APerformance.class);
        util.exportExcel(response, list, "表演管理数据");
    }

    /**
     * 获取表演管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:performance:query')")
    @GetMapping(value = "/{performanceId}")
    public AjaxResult getInfo(@PathVariable("performanceId") Long performanceId)
    {
        return success(aPerformanceService.selectAPerformanceByPerformanceId(performanceId));
    }

    /**
     * 新增表演管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:performance:add')")
    @Log(title = "表演管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody APerformance aPerformance)
    {
        return toAjax(aPerformanceService.insertAPerformance(aPerformance));
    }

    /**
     * 修改表演管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:performance:edit')")
    @Log(title = "表演管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody APerformance aPerformance)
    {
        return toAjax(aPerformanceService.updateAPerformance(aPerformance));
    }

    /**
     * 删除表演管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:performance:remove')")
    @Log(title = "表演管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{performanceIds}")
    public AjaxResult remove(@PathVariable Long[] performanceIds)
    {
        return toAjax(aPerformanceService.deleteAPerformanceByPerformanceIds(performanceIds));
    }

    /**
     * 导出表演管理列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:performance:export')")
    @Log(title = "表演管理", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, APerformance aPerformance)
    {
        List<APerformance> list = aPerformanceService.selectAPerformanceList(aPerformance);
        List<APerformanceExcel> excelList = new ArrayList<>();
        for (APerformance item : list) {
            APerformanceExcel excel = new APerformanceExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "表演管理数据", "表演列表", APerformanceExcel.class, excelList);
    }
}
