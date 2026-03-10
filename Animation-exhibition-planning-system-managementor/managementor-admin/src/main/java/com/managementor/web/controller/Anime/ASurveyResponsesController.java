package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.ASurveyResponses;
import com.managementor.Anime.domain.excel.ASurveyResponsesExcel;
import com.managementor.Anime.service.IASurveyResponsesService;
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
 * 问卷答复Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/responses")
public class ASurveyResponsesController extends BaseController
{
    @Autowired
    private IASurveyResponsesService aSurveyResponsesService;

    /**
     * 查询问卷答复列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:responses:list')")
    @GetMapping("/list")
    public TableDataInfo list(ASurveyResponses aSurveyResponses)
    {
        startPage();
        List<ASurveyResponses> list = aSurveyResponsesService.selectASurveyResponsesList(aSurveyResponses);
        return getDataTable(list);
    }

    /**
     * 导出问卷答复列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:responses:export')")
    @Log(title = "问卷答复", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ASurveyResponses aSurveyResponses)
    {
        List<ASurveyResponses> list = aSurveyResponsesService.selectASurveyResponsesList(aSurveyResponses);
        ExcelUtil<ASurveyResponses> util = new ExcelUtil<ASurveyResponses>(ASurveyResponses.class);
        util.exportExcel(response, list, "问卷答复数据");
    }

    /**
     * 获取问卷答复详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:responses:query')")
    @GetMapping(value = "/{responseId}")
    public AjaxResult getInfo(@PathVariable("responseId") Long responseId)
    {
        return success(aSurveyResponsesService.selectASurveyResponsesByResponseId(responseId));
    }

    /**
     * 新增问卷答复
     */
    @PreAuthorize("@ss.hasPermi('Anime:responses:add')")
    @Log(title = "问卷答复", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ASurveyResponses aSurveyResponses)
    {
        return toAjax(aSurveyResponsesService.insertASurveyResponses(aSurveyResponses));
    }

    /**
     * 修改问卷答复
     */
    @PreAuthorize("@ss.hasPermi('Anime:responses:edit')")
    @Log(title = "问卷答复", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ASurveyResponses aSurveyResponses)
    {
        return toAjax(aSurveyResponsesService.updateASurveyResponses(aSurveyResponses));
    }

    /**
     * 删除问卷答复
     */
    @PreAuthorize("@ss.hasPermi('Anime:responses:remove')")
    @Log(title = "问卷答复", businessType = BusinessType.DELETE)
	@DeleteMapping("/{responseIds}")
    public AjaxResult remove(@PathVariable Long[] responseIds)
    {
        return toAjax(aSurveyResponsesService.deleteASurveyResponsesByResponseIds(responseIds));
    }

    /**
     * 导出问卷答复列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:responses:export')")
    @Log(title = "问卷答复", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, ASurveyResponses aSurveyResponses)
    {
        List<ASurveyResponses> list = aSurveyResponsesService.selectASurveyResponsesList(aSurveyResponses);
        List<ASurveyResponsesExcel> excelList = new ArrayList<>();
        for (ASurveyResponses item : list) {
            ASurveyResponsesExcel excel = new ASurveyResponsesExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "问卷答复数据", "答复列表", ASurveyResponsesExcel.class, excelList);
    }
}
