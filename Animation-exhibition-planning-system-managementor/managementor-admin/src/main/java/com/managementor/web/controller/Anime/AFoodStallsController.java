package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.AFoodStalls;
import com.managementor.Anime.domain.excel.AFoodStallsExcel;
import com.managementor.Anime.service.IAFoodStallsService;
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
 * 餐饮管理Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/stalls")
public class AFoodStallsController extends BaseController
{
    @Autowired
    private IAFoodStallsService aFoodStallsService;

    /**
     * 查询餐饮管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:stalls:list')")
    @GetMapping("/list")
    public TableDataInfo list(AFoodStalls aFoodStalls)
    {
        startPage();
        List<AFoodStalls> list = aFoodStallsService.selectAFoodStallsList(aFoodStalls);
        return getDataTable(list);
    }

    /**
     * 导出餐饮管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:stalls:export')")
    @Log(title = "餐饮管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AFoodStalls aFoodStalls)
    {
        List<AFoodStalls> list = aFoodStallsService.selectAFoodStallsList(aFoodStalls);
        ExcelUtil<AFoodStalls> util = new ExcelUtil<AFoodStalls>(AFoodStalls.class);
        util.exportExcel(response, list, "餐饮管理数据");
    }

    /**
     * 获取餐饮管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:stalls:query')")
    @GetMapping(value = "/{stallId}")
    public AjaxResult getInfo(@PathVariable("stallId") Long stallId)
    {
        return success(aFoodStallsService.selectAFoodStallsByStallId(stallId));
    }

    /**
     * 新增餐饮管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:stalls:add')")
    @Log(title = "餐饮管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AFoodStalls aFoodStalls)
    {
        return toAjax(aFoodStallsService.insertAFoodStalls(aFoodStalls));
    }

    /**
     * 修改餐饮管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:stalls:edit')")
    @Log(title = "餐饮管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AFoodStalls aFoodStalls)
    {
        return toAjax(aFoodStallsService.updateAFoodStalls(aFoodStalls));
    }

    /**
     * 删除餐饮管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:stalls:remove')")
    @Log(title = "餐饮管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{stallIds}")
    public AjaxResult remove(@PathVariable Long[] stallIds)
    {
        return toAjax(aFoodStallsService.deleteAFoodStallsByStallIds(stallIds));
    }

    /**
     * 导出餐饮管理列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:stalls:export')")
    @Log(title = "餐饮管理", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, AFoodStalls aFoodStalls)
    {
        List<AFoodStalls> list = aFoodStallsService.selectAFoodStallsList(aFoodStalls);
        List<AFoodStallsExcel> excelList = new ArrayList<>();
        for (AFoodStalls item : list) {
            AFoodStallsExcel excel = new AFoodStallsExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "餐饮管理数据", "餐饮列表", AFoodStallsExcel.class, excelList);
    }
}
