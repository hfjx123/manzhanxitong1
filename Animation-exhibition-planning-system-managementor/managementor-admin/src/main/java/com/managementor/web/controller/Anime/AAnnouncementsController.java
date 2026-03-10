package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.AAnnouncements;
import com.managementor.Anime.domain.excel.AAnnouncementsExcel;
import com.managementor.Anime.service.IAAnnouncementsService;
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
 * 宣传信息Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/announcements")
public class AAnnouncementsController extends BaseController
{
    @Autowired
    private IAAnnouncementsService aAnnouncementsService;

    /**
     * 查询宣传信息列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:announcements:list')")
    @GetMapping("/list")
    public TableDataInfo list(AAnnouncements aAnnouncements)
    {
        startPage();
        List<AAnnouncements> list = aAnnouncementsService.selectAAnnouncementsList(aAnnouncements);
        return getDataTable(list);
    }

    /**
     * 导出宣传信息列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:announcements:export')")
    @Log(title = "宣传信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AAnnouncements aAnnouncements)
    {
        List<AAnnouncements> list = aAnnouncementsService.selectAAnnouncementsList(aAnnouncements);
        ExcelUtil<AAnnouncements> util = new ExcelUtil<AAnnouncements>(AAnnouncements.class);
        util.exportExcel(response, list, "宣传信息数据");
    }

    /**
     * 获取宣传信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:announcements:query')")
    @GetMapping(value = "/{announcementId}")
    public AjaxResult getInfo(@PathVariable("announcementId") Long announcementId)
    {
        return success(aAnnouncementsService.selectAAnnouncementsByAnnouncementId(announcementId));
    }

    /**
     * 新增宣传信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:announcements:add')")
    @Log(title = "宣传信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AAnnouncements aAnnouncements)
    {
        return toAjax(aAnnouncementsService.insertAAnnouncements(aAnnouncements));
    }

    /**
     * 修改宣传信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:announcements:edit')")
    @Log(title = "宣传信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AAnnouncements aAnnouncements)
    {
        return toAjax(aAnnouncementsService.updateAAnnouncements(aAnnouncements));
    }

    /**
     * 删除宣传信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:announcements:remove')")
    @Log(title = "宣传信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{announcementIds}")
    public AjaxResult remove(@PathVariable Long[] announcementIds)
    {
        return toAjax(aAnnouncementsService.deleteAAnnouncementsByAnnouncementIds(announcementIds));
    }

    /**
     * 导出宣传信息列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:announcements:export')")
    @Log(title = "宣传信息", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, AAnnouncements aAnnouncements)
    {
        List<AAnnouncements> list = aAnnouncementsService.selectAAnnouncementsList(aAnnouncements);
        List<AAnnouncementsExcel> excelList = new ArrayList<>();
        for (AAnnouncements item : list) {
            AAnnouncementsExcel excel = new AAnnouncementsExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "宣传信息数据", "公告列表", AAnnouncementsExcel.class, excelList);
    }
}
