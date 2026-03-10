package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.ATicket;
import com.managementor.Anime.domain.excel.ATicketExcel;
import com.managementor.Anime.service.IATicketService;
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
 * 门票管理Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/ticket")
public class ATicketController extends BaseController
{
    @Autowired
    private IATicketService aTicketService;

    /**
     * 查询门票管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:ticket:list')")
    @GetMapping("/list")
    public TableDataInfo list(ATicket aTicket)
    {
        startPage();
        List<ATicket> list = aTicketService.selectATicketList(aTicket);
        return getDataTable(list);
    }

    /**
     * 导出门票管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:ticket:export')")
    @Log(title = "门票管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ATicket aTicket)
    {
        List<ATicket> list = aTicketService.selectATicketList(aTicket);
        ExcelUtil<ATicket> util = new ExcelUtil<ATicket>(ATicket.class);
        util.exportExcel(response, list, "门票管理数据");
    }

    /**
     * 获取门票管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:ticket:query')")
    @GetMapping(value = "/{ticketId}")
    public AjaxResult getInfo(@PathVariable("ticketId") Long ticketId)
    {
        return success(aTicketService.selectATicketByTicketId(ticketId));
    }

    /**
     * 新增门票管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:ticket:add')")
    @Log(title = "门票管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ATicket aTicket)
    {
        return toAjax(aTicketService.insertATicket(aTicket));
    }

    /**
     * 修改门票管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:ticket:edit')")
    @Log(title = "门票管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ATicket aTicket)
    {
        return toAjax(aTicketService.updateATicket(aTicket));
    }

    /**
     * 删除门票管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:ticket:remove')")
    @Log(title = "门票管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ticketIds}")
    public AjaxResult remove(@PathVariable Long[] ticketIds)
    {
        return toAjax(aTicketService.deleteATicketByTicketIds(ticketIds));
    }

    /**
     * 导出门票管理列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:ticket:export')")
    @Log(title = "门票管理", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, ATicket aTicket)
    {
        List<ATicket> list = aTicketService.selectATicketList(aTicket);
        List<ATicketExcel> excelList = new ArrayList<>();
        for (ATicket item : list) {
            ATicketExcel excel = new ATicketExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "门票管理数据", "门票列表", ATicketExcel.class, excelList);
    }
}
