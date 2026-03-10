package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.ACostumes;
import com.managementor.Anime.domain.excel.ACostumesExcel;
import com.managementor.Anime.service.IACostumesService;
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
 * 动漫服饰Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/costumes")
public class ACostumesController extends BaseController
{
    @Autowired
    private IACostumesService aCostumesService;

    /**
     * 查询动漫服饰列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:costumes:list')")
    @GetMapping("/list")
    public TableDataInfo list(ACostumes aCostumes)
    {
        startPage();
        List<ACostumes> list = aCostumesService.selectACostumesList(aCostumes);
        return getDataTable(list);
    }

    /**
     * 导出动漫服饰列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:costumes:export')")
    @Log(title = "动漫服饰", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ACostumes aCostumes)
    {
        List<ACostumes> list = aCostumesService.selectACostumesList(aCostumes);
        ExcelUtil<ACostumes> util = new ExcelUtil<ACostumes>(ACostumes.class);
        util.exportExcel(response, list, "动漫服饰数据");
    }

    /**
     * 获取动漫服饰详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:costumes:query')")
    @GetMapping(value = "/{costumeId}")
    public AjaxResult getInfo(@PathVariable("costumeId") Long costumeId)
    {
        return success(aCostumesService.selectACostumesByCostumeId(costumeId));
    }

    /**
     * 新增动漫服饰
     */
    @PreAuthorize("@ss.hasPermi('Anime:costumes:add')")
    @Log(title = "动漫服饰", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ACostumes aCostumes)
    {
        return toAjax(aCostumesService.insertACostumes(aCostumes));
    }

    /**
     * 修改动漫服饰
     */
    @PreAuthorize("@ss.hasPermi('Anime:costumes:edit')")
    @Log(title = "动漫服饰", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ACostumes aCostumes)
    {
        return toAjax(aCostumesService.updateACostumes(aCostumes));
    }

    /**
     * 删除动漫服饰
     */
    @PreAuthorize("@ss.hasPermi('Anime:costumes:remove')")
    @Log(title = "动漫服饰", businessType = BusinessType.DELETE)
	@DeleteMapping("/{costumeIds}")
    public AjaxResult remove(@PathVariable Long[] costumeIds)
    {
        return toAjax(aCostumesService.deleteACostumesByCostumeIds(costumeIds));
    }

    /**
     * 导出动漫服饰列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:costumes:export')")
    @Log(title = "动漫服饰", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, ACostumes aCostumes)
    {
        List<ACostumes> list = aCostumesService.selectACostumesList(aCostumes);
        List<ACostumesExcel> excelList = new ArrayList<>();
        for (ACostumes item : list) {
            ACostumesExcel excel = new ACostumesExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "动漫服饰数据", "服饰列表", ACostumesExcel.class, excelList);
    }
}
