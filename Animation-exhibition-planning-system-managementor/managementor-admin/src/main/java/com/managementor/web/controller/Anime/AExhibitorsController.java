package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.AExhibitors;
import com.managementor.Anime.domain.excel.AExhibitorsExcel;
import com.managementor.Anime.service.IAExhibitorsService;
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
 * 参展商信息Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/exhibitors")
public class AExhibitorsController extends BaseController
{
    @Autowired
    private IAExhibitorsService aExhibitorsService;

    /**
     * 查询参展商信息列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:exhibitors:list')")
    @GetMapping("/list")
    public TableDataInfo list(AExhibitors aExhibitors)
    {
        startPage();
        List<AExhibitors> list = aExhibitorsService.selectAExhibitorsList(aExhibitors);
        return getDataTable(list);
    }

    /**
     * 导出参展商信息列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:exhibitors:export')")
    @Log(title = "参展商信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AExhibitors aExhibitors)
    {
        List<AExhibitors> list = aExhibitorsService.selectAExhibitorsList(aExhibitors);
        ExcelUtil<AExhibitors> util = new ExcelUtil<AExhibitors>(AExhibitors.class);
        util.exportExcel(response, list, "参展商信息数据");
    }

    /**
     * 获取参展商信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:exhibitors:query')")
    @GetMapping(value = "/{exhibitorId}")
    public AjaxResult getInfo(@PathVariable("exhibitorId") Long exhibitorId)
    {
        return success(aExhibitorsService.selectAExhibitorsByExhibitorId(exhibitorId));
    }

    /**
     * 新增参展商信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:exhibitors:add')")
    @Log(title = "参展商信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AExhibitors aExhibitors)
    {
        return toAjax(aExhibitorsService.insertAExhibitors(aExhibitors));
    }

    /**
     * 修改参展商信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:exhibitors:edit')")
    @Log(title = "参展商信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AExhibitors aExhibitors)
    {
        return toAjax(aExhibitorsService.updateAExhibitors(aExhibitors));
    }

    /**
     * 删除参展商信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:exhibitors:remove')")
    @Log(title = "参展商信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{exhibitorIds}")
    public AjaxResult remove(@PathVariable Long[] exhibitorIds)
    {
        return toAjax(aExhibitorsService.deleteAExhibitorsByExhibitorIds(exhibitorIds));
    }

    /**
     * 导出参展商信息列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:exhibitors:export')")
    @Log(title = "参展商信息", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, AExhibitors aExhibitors)
    {
        List<AExhibitors> list = aExhibitorsService.selectAExhibitorsList(aExhibitors);
        List<AExhibitorsExcel> excelList = new ArrayList<>();
        for (AExhibitors item : list) {
            AExhibitorsExcel excel = new AExhibitorsExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "参展商信息数据", "参展商列表", AExhibitorsExcel.class, excelList);
    }
}
