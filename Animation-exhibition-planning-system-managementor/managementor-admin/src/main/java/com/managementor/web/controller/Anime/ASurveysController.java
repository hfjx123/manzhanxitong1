package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.ASurveys;
import com.managementor.Anime.domain.excel.ASurveysExcel;
import com.managementor.Anime.service.IASurveysService;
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
 * 问卷管理Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/surveys")
public class ASurveysController extends BaseController
{
    @Autowired
    private IASurveysService aSurveysService;

    /**
     * 查询问卷管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:surveys:list')")
    @GetMapping("/list")
    public TableDataInfo list(ASurveys aSurveys)
    {
        startPage();
        List<ASurveys> list = aSurveysService.selectASurveysList(aSurveys);
        return getDataTable(list);
    }

    /**
     * 导出问卷管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:surveys:export')")
    @Log(title = "问卷管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ASurveys aSurveys)
    {
        List<ASurveys> list = aSurveysService.selectASurveysList(aSurveys);
        ExcelUtil<ASurveys> util = new ExcelUtil<ASurveys>(ASurveys.class);
        util.exportExcel(response, list, "问卷管理数据");
    }

    /**
     * 获取问卷管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:surveys:query')")
    @GetMapping(value = "/{surveyId}")
    public AjaxResult getInfo(@PathVariable("surveyId") Long surveyId)
    {
        return success(aSurveysService.selectASurveysBySurveyId(surveyId));
    }

    /**
     * 新增问卷管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:surveys:add')")
    @Log(title = "问卷管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ASurveys aSurveys)
    {
        return toAjax(aSurveysService.insertASurveys(aSurveys));
    }

    /**
     * 修改问卷管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:surveys:edit')")
    @Log(title = "问卷管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ASurveys aSurveys)
    {
        return toAjax(aSurveysService.updateASurveys(aSurveys));
    }

    /**
     * 删除问卷管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:surveys:remove')")
    @Log(title = "问卷管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{surveyIds}")
    public AjaxResult remove(@PathVariable Long[] surveyIds)
    {
        return toAjax(aSurveysService.deleteASurveysBySurveyIds(surveyIds));
    }

    /**
     * 导出问卷管理列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:surveys:export')")
    @Log(title = "问卷管理", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, ASurveys aSurveys)
    {
        List<ASurveys> list = aSurveysService.selectASurveysList(aSurveys);
        List<ASurveysExcel> excelList = new ArrayList<>();
        for (ASurveys item : list) {
            ASurveysExcel excel = new ASurveysExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "问卷管理数据", "问卷列表", ASurveysExcel.class, excelList);
    }
}
