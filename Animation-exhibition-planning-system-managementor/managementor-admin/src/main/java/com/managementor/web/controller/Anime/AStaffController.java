package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.AStaff;
import com.managementor.Anime.domain.excel.AStaffExcel;
import com.managementor.Anime.service.IAStaffService;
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
 * 人员管理Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/staff")
public class AStaffController extends BaseController
{
    @Autowired
    private IAStaffService aStaffService;

    /**
     * 查询人员管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:staff:list')")
    @GetMapping("/list")
    public TableDataInfo list(AStaff aStaff)
    {
        startPage();
        List<AStaff> list = aStaffService.selectAStaffList(aStaff);
        return getDataTable(list);
    }

    /**
     * 导出人员管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:staff:export')")
    @Log(title = "人员管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AStaff aStaff)
    {
        List<AStaff> list = aStaffService.selectAStaffList(aStaff);
        ExcelUtil<AStaff> util = new ExcelUtil<AStaff>(AStaff.class);
        util.exportExcel(response, list, "人员管理数据");
    }

    /**
     * 获取人员管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:staff:query')")
    @GetMapping(value = "/{staffId}")
    public AjaxResult getInfo(@PathVariable("staffId") Long staffId)
    {
        return success(aStaffService.selectAStaffByStaffId(staffId));
    }

    /**
     * 新增人员管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:staff:add')")
    @Log(title = "人员管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AStaff aStaff)
    {
        return toAjax(aStaffService.insertAStaff(aStaff));
    }

    /**
     * 修改人员管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:staff:edit')")
    @Log(title = "人员管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AStaff aStaff)
    {
        return toAjax(aStaffService.updateAStaff(aStaff));
    }

    /**
     * 删除人员管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:staff:remove')")
    @Log(title = "人员管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{staffIds}")
    public AjaxResult remove(@PathVariable Long[] staffIds)
    {
        return toAjax(aStaffService.deleteAStaffByStaffIds(staffIds));
    }

    /**
     * 导出人员管理列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:staff:export')")
    @Log(title = "人员管理", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, AStaff aStaff)
    {
        List<AStaff> list = aStaffService.selectAStaffList(aStaff);
        List<AStaffExcel> excelList = new ArrayList<>();
        for (AStaff item : list) {
            AStaffExcel excel = new AStaffExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "人员管理数据", "人员列表", AStaffExcel.class, excelList);
    }
}
