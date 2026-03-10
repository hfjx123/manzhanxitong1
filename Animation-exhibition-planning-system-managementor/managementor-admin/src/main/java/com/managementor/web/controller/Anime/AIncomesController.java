package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.AIncomes;
import com.managementor.Anime.domain.excel.AIncomesExcel;
import com.managementor.Anime.service.IAIncomesService;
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
 * 收入管理Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/incomes")
public class AIncomesController extends BaseController
{
    @Autowired
    private IAIncomesService aIncomesService;

    /**
     * 查询收入管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:incomes:list')")
    @GetMapping("/list")
    public TableDataInfo list(AIncomes aIncomes)
    {
        startPage();
        List<AIncomes> list = aIncomesService.selectAIncomesList(aIncomes);
        return getDataTable(list);
    }

    /**
     * 导出收入管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:incomes:export')")
    @Log(title = "收入管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AIncomes aIncomes)
    {
        List<AIncomes> list = aIncomesService.selectAIncomesList(aIncomes);
        ExcelUtil<AIncomes> util = new ExcelUtil<AIncomes>(AIncomes.class);
        util.exportExcel(response, list, "收入管理数据");
    }

    /**
     * 获取收入管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:incomes:query')")
    @GetMapping(value = "/{incomeId}")
    public AjaxResult getInfo(@PathVariable("incomeId") Long incomeId)
    {
        return success(aIncomesService.selectAIncomesByIncomeId(incomeId));
    }

    /**
     * 新增收入管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:incomes:add')")
    @Log(title = "收入管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AIncomes aIncomes)
    {
        return toAjax(aIncomesService.insertAIncomes(aIncomes));
    }

    /**
     * 修改收入管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:incomes:edit')")
    @Log(title = "收入管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AIncomes aIncomes)
    {
        return toAjax(aIncomesService.updateAIncomes(aIncomes));
    }

    /**
     * 删除收入管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:incomes:remove')")
    @Log(title = "收入管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{incomeIds}")
    public AjaxResult remove(@PathVariable Long[] incomeIds)
    {
        return toAjax(aIncomesService.deleteAIncomesByIncomeIds(incomeIds));
    }

    /**
     * 导出收入管理列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:incomes:export')")
    @Log(title = "收入管理", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, AIncomes aIncomes)
    {
        List<AIncomes> list = aIncomesService.selectAIncomesList(aIncomes);
        List<AIncomesExcel> excelList = new ArrayList<>();
        for (AIncomes item : list) {
            AIncomesExcel excel = new AIncomesExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "收入管理数据", "收入列表", AIncomesExcel.class, excelList);
    }
}
