package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.AExpenses;
import com.managementor.Anime.domain.excel.AExpensesExcel;
import com.managementor.Anime.service.IAExpensesService;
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
 * 支出管理Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/expenses")
public class AExpensesController extends BaseController
{
    @Autowired
    private IAExpensesService aExpensesService;

    /**
     * 查询支出管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:expenses:list')")
    @GetMapping("/list")
    public TableDataInfo list(AExpenses aExpenses)
    {
        startPage();
        List<AExpenses> list = aExpensesService.selectAExpensesList(aExpenses);
        return getDataTable(list);
    }

    /**
     * 导出支出管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:expenses:export')")
    @Log(title = "支出管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AExpenses aExpenses)
    {
        List<AExpenses> list = aExpensesService.selectAExpensesList(aExpenses);
        ExcelUtil<AExpenses> util = new ExcelUtil<AExpenses>(AExpenses.class);
        util.exportExcel(response, list, "支出管理数据");
    }

    /**
     * 获取支出管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:expenses:query')")
    @GetMapping(value = "/{expenseId}")
    public AjaxResult getInfo(@PathVariable("expenseId") Long expenseId)
    {
        return success(aExpensesService.selectAExpensesByExpenseId(expenseId));
    }

    /**
     * 新增支出管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:expenses:add')")
    @Log(title = "支出管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AExpenses aExpenses)
    {
        return toAjax(aExpensesService.insertAExpenses(aExpenses));
    }

    /**
     * 修改支出管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:expenses:edit')")
    @Log(title = "支出管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AExpenses aExpenses)
    {
        return toAjax(aExpensesService.updateAExpenses(aExpenses));
    }

    /**
     * 删除支出管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:expenses:remove')")
    @Log(title = "支出管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{expenseIds}")
    public AjaxResult remove(@PathVariable Long[] expenseIds)
    {
        return toAjax(aExpensesService.deleteAExpensesByExpenseIds(expenseIds));
    }

    /**
     * 导出支出管理列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:expenses:export')")
    @Log(title = "支出管理", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, AExpenses aExpenses)
    {
        List<AExpenses> list = aExpensesService.selectAExpensesList(aExpenses);
        List<AExpensesExcel> excelList = new ArrayList<>();
        for (AExpenses item : list) {
            AExpensesExcel excel = new AExpensesExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "支出管理数据", "支出列表", AExpensesExcel.class, excelList);
    }
}
