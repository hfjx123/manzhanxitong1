package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.ACompetitionapplications;
import com.managementor.Anime.domain.excel.ACompetitionapplicationsExcel;
import com.managementor.Anime.service.IACompetitionapplicationsService;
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
 * 比赛申请Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/competitionapplications")
public class ACompetitionapplicationsController extends BaseController
{
    @Autowired
    private IACompetitionapplicationsService aCompetitionapplicationsService;

    /**
     * 查询比赛申请列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:competitionapplications:list')")
    @GetMapping("/list")
    public TableDataInfo list(ACompetitionapplications aCompetitionapplications)
    {
        startPage();
        List<ACompetitionapplications> list = aCompetitionapplicationsService.selectACompetitionapplicationsList(aCompetitionapplications);
        return getDataTable(list);
    }

    /**
     * 导出比赛申请列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:competitionapplications:export')")
    @Log(title = "比赛申请", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ACompetitionapplications aCompetitionapplications)
    {
        List<ACompetitionapplications> list = aCompetitionapplicationsService.selectACompetitionapplicationsList(aCompetitionapplications);
        ExcelUtil<ACompetitionapplications> util = new ExcelUtil<ACompetitionapplications>(ACompetitionapplications.class);
        util.exportExcel(response, list, "比赛申请数据");
    }

    /**
     * 获取比赛申请详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:competitionapplications:query')")
    @GetMapping(value = "/{applicationId}")
    public AjaxResult getInfo(@PathVariable("applicationId") Long applicationId)
    {
        return success(aCompetitionapplicationsService.selectACompetitionapplicationsByApplicationId(applicationId));
    }

    /**
     * 新增比赛申请
     */
    @PreAuthorize("@ss.hasPermi('Anime:competitionapplications:add')")
    @Log(title = "比赛申请", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ACompetitionapplications aCompetitionapplications)
    {
        return toAjax(aCompetitionapplicationsService.insertACompetitionapplications(aCompetitionapplications));
    }

    /**
     * 修改比赛申请
     */
    @PreAuthorize("@ss.hasPermi('Anime:competitionapplications:edit')")
    @Log(title = "比赛申请", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ACompetitionapplications aCompetitionapplications)
    {
        return toAjax(aCompetitionapplicationsService.updateACompetitionapplications(aCompetitionapplications));
    }

    /**
     * 删除比赛申请
     */
    @PreAuthorize("@ss.hasPermi('Anime:competitionapplications:remove')")
    @Log(title = "比赛申请", businessType = BusinessType.DELETE)
	@DeleteMapping("/{applicationIds}")
    public AjaxResult remove(@PathVariable Long[] applicationIds)
    {
        return toAjax(aCompetitionapplicationsService.deleteACompetitionapplicationsByApplicationIds(applicationIds));
    }

    /**
     * 导出比赛申请列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:competitionapplications:export')")
    @Log(title = "比赛申请", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, ACompetitionapplications aCompetitionapplications)
    {
        List<ACompetitionapplications> list = aCompetitionapplicationsService.selectACompetitionapplicationsList(aCompetitionapplications);
        List<ACompetitionapplicationsExcel> excelList = new ArrayList<>();
        for (ACompetitionapplications item : list) {
            ACompetitionapplicationsExcel excel = new ACompetitionapplicationsExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "比赛申请数据", "申请列表", ACompetitionapplicationsExcel.class, excelList);
    }
}
