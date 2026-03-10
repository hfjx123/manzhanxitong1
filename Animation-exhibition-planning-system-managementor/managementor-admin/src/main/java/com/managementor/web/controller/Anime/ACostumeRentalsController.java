package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.ACostumeRentals;
import com.managementor.Anime.domain.excel.ACostumeRentalsExcel;
import com.managementor.Anime.service.IACostumeRentalsService;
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
 * 租赁记录Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/rentals")
public class ACostumeRentalsController extends BaseController
{
    @Autowired
    private IACostumeRentalsService aCostumeRentalsService;

    /**
     * 查询租赁记录列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:rentals:list')")
    @GetMapping("/list")
    public TableDataInfo list(ACostumeRentals aCostumeRentals)
    {
        startPage();
        List<ACostumeRentals> list = aCostumeRentalsService.selectACostumeRentalsList(aCostumeRentals);
        return getDataTable(list);
    }

    /**
     * 导出租赁记录列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:rentals:export')")
    @Log(title = "租赁记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ACostumeRentals aCostumeRentals)
    {
        List<ACostumeRentals> list = aCostumeRentalsService.selectACostumeRentalsList(aCostumeRentals);
        ExcelUtil<ACostumeRentals> util = new ExcelUtil<ACostumeRentals>(ACostumeRentals.class);
        util.exportExcel(response, list, "租赁记录数据");
    }

    /**
     * 获取租赁记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:rentals:query')")
    @GetMapping(value = "/{rentalId}")
    public AjaxResult getInfo(@PathVariable("rentalId") Long rentalId)
    {
        return success(aCostumeRentalsService.selectACostumeRentalsByRentalId(rentalId));
    }

    /**
     * 新增租赁记录
     */
    @PreAuthorize("@ss.hasPermi('Anime:rentals:add')")
    @Log(title = "租赁记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ACostumeRentals aCostumeRentals)
    {
        return toAjax(aCostumeRentalsService.insertACostumeRentals(aCostumeRentals));
    }

    /**
     * 修改租赁记录
     */
    @PreAuthorize("@ss.hasPermi('Anime:rentals:edit')")
    @Log(title = "租赁记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ACostumeRentals aCostumeRentals)
    {
        return toAjax(aCostumeRentalsService.updateACostumeRentals(aCostumeRentals));
    }

    /**
     * 删除租赁记录
     */
    @PreAuthorize("@ss.hasPermi('Anime:rentals:remove')")
    @Log(title = "租赁记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{rentalIds}")
    public AjaxResult remove(@PathVariable Long[] rentalIds)
    {
        return toAjax(aCostumeRentalsService.deleteACostumeRentalsByRentalIds(rentalIds));
    }

    /**
     * 导出租赁记录列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:rentals:export')")
    @Log(title = "租赁记录", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, ACostumeRentals aCostumeRentals)
    {
        List<ACostumeRentals> list = aCostumeRentalsService.selectACostumeRentalsList(aCostumeRentals);
        List<ACostumeRentalsExcel> excelList = new ArrayList<>();
        for (ACostumeRentals item : list) {
            ACostumeRentalsExcel excel = new ACostumeRentalsExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "租赁记录数据", "租赁列表", ACostumeRentalsExcel.class, excelList);
    }
}
