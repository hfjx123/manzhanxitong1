package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.ABooths;
import com.managementor.Anime.domain.excel.ABoothsExcel;
import com.managementor.Anime.service.IABoothsService;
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
 * 展位管理Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/booths")
public class ABoothsController extends BaseController
{
    @Autowired
    private IABoothsService aBoothsService;

    /**
     * 查询展位管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:booths:list')")
    @GetMapping("/list")
    public TableDataInfo list(ABooths aBooths)
    {
        startPage();
        List<ABooths> list = aBoothsService.selectABoothsList(aBooths);
        return getDataTable(list);
    }

    /**
     * 导出展位管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:booths:export')")
    @Log(title = "展位管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ABooths aBooths)
    {
        List<ABooths> list = aBoothsService.selectABoothsList(aBooths);
        ExcelUtil<ABooths> util = new ExcelUtil<ABooths>(ABooths.class);
        util.exportExcel(response, list, "展位管理数据");
    }

    /**
     * 获取展位管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:booths:query')")
    @GetMapping(value = "/{boothId}")
    public AjaxResult getInfo(@PathVariable("boothId") Long boothId)
    {
        return success(aBoothsService.selectABoothsByBoothId(boothId));
    }

    /**
     * 新增展位管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:booths:add')")
    @Log(title = "展位管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ABooths aBooths)
    {
        return toAjax(aBoothsService.insertABooths(aBooths));
    }

    /**
     * 修改展位管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:booths:edit')")
    @Log(title = "展位管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ABooths aBooths)
    {
        return toAjax(aBoothsService.updateABooths(aBooths));
    }

    /**
     * 删除展位管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:booths:remove')")
    @Log(title = "展位管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{boothIds}")
    public AjaxResult remove(@PathVariable Long[] boothIds)
    {
        return toAjax(aBoothsService.deleteABoothsByBoothIds(boothIds));
    }

    /**
     * 导出展位管理列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:booths:export')")
    @Log(title = "展位管理", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, ABooths aBooths)
    {
        List<ABooths> list = aBoothsService.selectABoothsList(aBooths);
        List<ABoothsExcel> excelList = new ArrayList<>();
        for (ABooths item : list) {
            ABoothsExcel excel = new ABoothsExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "展位管理数据", "展位列表", ABoothsExcel.class, excelList);
    }
}
