package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.ATicketOrders;
import com.managementor.Anime.service.IATicketOrdersService;
import com.managementor.common.annotation.Log;
import com.managementor.common.core.controller.BaseController;
import com.managementor.common.core.domain.AjaxResult;
import com.managementor.common.core.page.TableDataInfo;
import com.managementor.common.enums.BusinessType;
import com.managementor.common.utils.poi.ExcelUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 门票订单Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/orders")
public class ATicketOrdersController extends BaseController
{
    @Autowired
    private IATicketOrdersService aTicketOrdersService;

    /**
     * 查询门票订单列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:orders:list')")
    @GetMapping("/list")
    public TableDataInfo list(ATicketOrders aTicketOrders)
    {
        startPage();
        List<ATicketOrders> list = aTicketOrdersService.selectATicketOrdersList(aTicketOrders);
        return getDataTable(list);
    }

    /**
     * 导出门票订单列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:orders:export')")
    @Log(title = "门票订单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ATicketOrders aTicketOrders)
    {
        List<ATicketOrders> list = aTicketOrdersService.selectATicketOrdersList(aTicketOrders);
        ExcelUtil<ATicketOrders> util = new ExcelUtil<ATicketOrders>(ATicketOrders.class);
        util.exportExcel(response, list, "门票订单数据");
    }

    /**
     * 获取门票订单详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:orders:query')")
    @GetMapping(value = "/{orderId}")
    public AjaxResult getInfo(@PathVariable("orderId") Long orderId)
    {
        return success(aTicketOrdersService.selectATicketOrdersByOrderId(orderId));
    }

    /**
     * 新增门票订单
     */
    @PreAuthorize("@ss.hasPermi('Anime:orders:add')")
    @Log(title = "门票订单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ATicketOrders aTicketOrders)
    {
        return toAjax(aTicketOrdersService.insertATicketOrders(aTicketOrders));
    }

    /**
     * 修改门票订单
     */
    @PreAuthorize("@ss.hasPermi('Anime:orders:edit')")
    @Log(title = "门票订单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ATicketOrders aTicketOrders)
    {
        return toAjax(aTicketOrdersService.updateATicketOrders(aTicketOrders));
    }

    /**
     * 删除门票订单
     */
    @PreAuthorize("@ss.hasPermi('Anime:orders:remove')")
    @Log(title = "门票订单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{orderIds}")
    public AjaxResult remove(@PathVariable Long[] orderIds)
    {
        return toAjax(aTicketOrdersService.deleteATicketOrdersByOrderIds(orderIds));
    }
}
