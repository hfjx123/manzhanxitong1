package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.ACompetitions;
import com.managementor.Anime.domain.excel.ACompetitionsExcel;
import com.managementor.Anime.service.IACompetitionsService;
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
 * 比赛管理Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/competitions")
public class ACompetitionsController extends BaseController
{
    @Autowired
    private IACompetitionsService aCompetitionsService;

    /**
     * 查询比赛管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:competitions:list')")
    @GetMapping("/list")
    public TableDataInfo list(ACompetitions aCompetitions)
    {
        startPage();
        List<ACompetitions> list = aCompetitionsService.selectACompetitionsList(aCompetitions);
        return getDataTable(list);
    }

    /**
     * 导出比赛管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:competitions:export')")
    @Log(title = "比赛管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ACompetitions aCompetitions)
    {
        List<ACompetitions> list = aCompetitionsService.selectACompetitionsList(aCompetitions);
        ExcelUtil<ACompetitions> util = new ExcelUtil<ACompetitions>(ACompetitions.class);
        util.exportExcel(response, list, "比赛管理数据");
    }

    /**
     * 获取比赛管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:competitions:query')")
    @GetMapping(value = "/{competitionId}")
    public AjaxResult getInfo(@PathVariable("competitionId") Long competitionId)
    {
        return success(aCompetitionsService.selectACompetitionsByCompetitionId(competitionId));
    }

    /**
     * 新增比赛管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:competitions:add')")
    @Log(title = "比赛管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ACompetitions aCompetitions)
    {
        return toAjax(aCompetitionsService.insertACompetitions(aCompetitions));
    }

    /**
     * 修改比赛管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:competitions:edit')")
    @Log(title = "比赛管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ACompetitions aCompetitions)
    {
        return toAjax(aCompetitionsService.updateACompetitions(aCompetitions));
    }

    /**
     * 删除比赛管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:competitions:remove')")
    @Log(title = "比赛管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{competitionIds}")
    public AjaxResult remove(@PathVariable Long[] competitionIds)
    {
        return toAjax(aCompetitionsService.deleteACompetitionsByCompetitionIds(competitionIds));
    }

    /**
     * 导出比赛管理列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:competitions:export')")
    @Log(title = "比赛管理", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, ACompetitions aCompetitions)
    {
        List<ACompetitions> list = aCompetitionsService.selectACompetitionsList(aCompetitions);
        List<ACompetitionsExcel> excelList = new ArrayList<>();
        for (ACompetitions item : list) {
            ACompetitionsExcel excel = new ACompetitionsExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "比赛管理数据", "比赛列表", ACompetitionsExcel.class, excelList);
    }
}
