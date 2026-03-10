package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.AFeedback;
import com.managementor.Anime.domain.excel.AFeedbackExcel;
import com.managementor.Anime.service.IAFeedbackService;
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
 * 投诉建议Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/feedback")
public class AFeedbackController extends BaseController
{
    @Autowired
    private IAFeedbackService aFeedbackService;

    /**
     * 查询投诉建议列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:feedback:list')")
    @GetMapping("/list")
    public TableDataInfo list(AFeedback aFeedback)
    {
        startPage();
        List<AFeedback> list = aFeedbackService.selectAFeedbackList(aFeedback);
        return getDataTable(list);
    }

    /**
     * 导出投诉建议列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:feedback:export')")
    @Log(title = "投诉建议", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AFeedback aFeedback)
    {
        List<AFeedback> list = aFeedbackService.selectAFeedbackList(aFeedback);
        ExcelUtil<AFeedback> util = new ExcelUtil<AFeedback>(AFeedback.class);
        util.exportExcel(response, list, "投诉建议数据");
    }

    /**
     * 获取投诉建议详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:feedback:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(aFeedbackService.selectAFeedbackById(id));
    }

    /**
     * 新增投诉建议
     */
    @PreAuthorize("@ss.hasPermi('Anime:feedback:add')")
    @Log(title = "投诉建议", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AFeedback aFeedback)
    {
        return toAjax(aFeedbackService.insertAFeedback(aFeedback));
    }

    /**
     * 修改投诉建议
     */
    @PreAuthorize("@ss.hasPermi('Anime:feedback:edit')")
    @Log(title = "投诉建议", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AFeedback aFeedback)
    {
        return toAjax(aFeedbackService.updateAFeedback(aFeedback));
    }

    /**
     * 删除投诉建议
     */
    @PreAuthorize("@ss.hasPermi('Anime:feedback:remove')")
    @Log(title = "投诉建议", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(aFeedbackService.deleteAFeedbackByIds(ids));
    }

    /**
     * 导出投诉建议列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:feedback:export')")
    @Log(title = "投诉建议", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, AFeedback aFeedback)
    {
        List<AFeedback> list = aFeedbackService.selectAFeedbackList(aFeedback);
        List<AFeedbackExcel> excelList = new ArrayList<>();
        for (AFeedback item : list) {
            AFeedbackExcel excel = new AFeedbackExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "投诉建议数据", "反馈列表", AFeedbackExcel.class, excelList);
    }
}
