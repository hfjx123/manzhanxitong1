package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.ABoothApplications;
import com.managementor.Anime.domain.excel.ABoothApplicationsExcel;
import com.managementor.Anime.service.IABoothApplicationsService;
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
 * 展位申请Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/applications")
public class ABoothApplicationsController extends BaseController
{
    @Autowired
    private IABoothApplicationsService aBoothApplicationsService;

    /**
     * 查询展位申请列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:applications:list')")
    @GetMapping("/list")
    public TableDataInfo list(ABoothApplications aBoothApplications)
    {
        startPage();
        List<ABoothApplications> list = aBoothApplicationsService.selectABoothApplicationsList(aBoothApplications);
        return getDataTable(list);
    }

    /**
     * 导出展位申请列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:applications:export')")
    @Log(title = "展位申请", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ABoothApplications aBoothApplications)
    {
        List<ABoothApplications> list = aBoothApplicationsService.selectABoothApplicationsList(aBoothApplications);
        ExcelUtil<ABoothApplications> util = new ExcelUtil<ABoothApplications>(ABoothApplications.class);
        util.exportExcel(response, list, "展位申请数据");
    }

    /**
     * 获取展位申请详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:applications:query')")
    @GetMapping(value = "/{applicationId}")
    public AjaxResult getInfo(@PathVariable("applicationId") Long applicationId)
    {
        return success(aBoothApplicationsService.selectABoothApplicationsByApplicationId(applicationId));
    }

    /**
     * 新增展位申请
     */
    @PreAuthorize("@ss.hasPermi('Anime:applications:add')")
    @Log(title = "展位申请", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ABoothApplications aBoothApplications)
    {
        return toAjax(aBoothApplicationsService.insertABoothApplications(aBoothApplications));
    }

    /**
     * 修改展位申请
     */
    @PreAuthorize("@ss.hasPermi('Anime:applications:edit')")
    @Log(title = "展位申请", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ABoothApplications aBoothApplications)
    {
        return toAjax(aBoothApplicationsService.updateABoothApplications(aBoothApplications));
    }

    /**
     * 删除展位申请
     */
    @PreAuthorize("@ss.hasPermi('Anime:applications:remove')")
    @Log(title = "展位申请", businessType = BusinessType.DELETE)
	@DeleteMapping("/{applicationIds}")
    public AjaxResult remove(@PathVariable Long[] applicationIds)
    {
        return toAjax(aBoothApplicationsService.deleteABoothApplicationsByApplicationIds(applicationIds));
    }

    /**
     * 导出展位申请列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:applications:export')")
    @Log(title = "展位申请", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, ABoothApplications aBoothApplications)
    {
        List<ABoothApplications> list = aBoothApplicationsService.selectABoothApplicationsList(aBoothApplications);
        List<ABoothApplicationsExcel> excelList = new ArrayList<>();
        for (ABoothApplications item : list) {
            ABoothApplicationsExcel excel = new ABoothApplicationsExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "展位申请数据", "申请列表", ABoothApplicationsExcel.class, excelList);
    }
}
