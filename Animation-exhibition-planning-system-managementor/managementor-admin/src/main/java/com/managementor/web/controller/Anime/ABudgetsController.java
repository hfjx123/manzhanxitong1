package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.ABudgets;
import com.managementor.Anime.domain.excel.ABudgetsExcel;
import com.managementor.Anime.service.IABudgetsService;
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
 * 预算管理Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/budgets")
public class ABudgetsController extends BaseController
{
    @Autowired
    private IABudgetsService aBudgetsService;

    /**
     * 查询预算管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:budgets:list')")
    @GetMapping("/list")
    public TableDataInfo list(ABudgets aBudgets)
    {
        startPage();
        List<ABudgets> list = aBudgetsService.selectABudgetsList(aBudgets);
        return getDataTable(list);
    }

    /**
     * 导出预算管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:budgets:export')")
    @Log(title = "预算管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ABudgets aBudgets)
    {
        List<ABudgets> list = aBudgetsService.selectABudgetsList(aBudgets);
        ExcelUtil<ABudgets> util = new ExcelUtil<ABudgets>(ABudgets.class);
        util.exportExcel(response, list, "预算管理数据");
    }

    /**
     * 获取预算管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:budgets:query')")
    @GetMapping(value = "/{budgetId}")
    public AjaxResult getInfo(@PathVariable("budgetId") Long budgetId)
    {
        return success(aBudgetsService.selectABudgetsByBudgetId(budgetId));
    }

    /**
     * 新增预算管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:budgets:add')")
    @Log(title = "预算管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ABudgets aBudgets)
    {
        return toAjax(aBudgetsService.insertABudgets(aBudgets));
    }

    /**
     * 修改预算管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:budgets:edit')")
    @Log(title = "预算管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ABudgets aBudgets)
    {
        return toAjax(aBudgetsService.updateABudgets(aBudgets));
    }

    /**
     * 删除预算管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:budgets:remove')")
    @Log(title = "预算管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{budgetIds}")
    public AjaxResult remove(@PathVariable Long[] budgetIds)
    {
        return toAjax(aBudgetsService.deleteABudgetsByBudgetIds(budgetIds));
    }

    /**
     * 导出预算管理列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:budgets:export')")
    @Log(title = "预算管理", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, ABudgets aBudgets)
    {
        List<ABudgets> list = aBudgetsService.selectABudgetsList(aBudgets);
        List<ABudgetsExcel> excelList = new ArrayList<>();
        for (ABudgets item : list) {
            ABudgetsExcel excel = new ABudgetsExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "预算管理数据", "预算列表", ABudgetsExcel.class, excelList);
    }
}
