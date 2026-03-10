package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.ALotteries;
import com.managementor.Anime.domain.excel.ALotteriesExcel;
import com.managementor.Anime.service.IALotteriesService;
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
 * 抽奖活动Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/lotteries")
public class ALotteriesController extends BaseController
{
    @Autowired
    private IALotteriesService aLotteriesService;

    /**
     * 查询抽奖活动列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:lotteries:list')")
    @GetMapping("/list")
    public TableDataInfo list(ALotteries aLotteries)
    {
        startPage();
        List<ALotteries> list = aLotteriesService.selectALotteriesList(aLotteries);
        return getDataTable(list);
    }

    /**
     * 导出抽奖活动列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:lotteries:export')")
    @Log(title = "抽奖活动", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ALotteries aLotteries)
    {
        List<ALotteries> list = aLotteriesService.selectALotteriesList(aLotteries);
        ExcelUtil<ALotteries> util = new ExcelUtil<ALotteries>(ALotteries.class);
        util.exportExcel(response, list, "抽奖活动数据");
    }

    /**
     * 获取抽奖活动详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:lotteries:query')")
    @GetMapping(value = "/{lotteryId}")
    public AjaxResult getInfo(@PathVariable("lotteryId") Long lotteryId)
    {
        return success(aLotteriesService.selectALotteriesByLotteryId(lotteryId));
    }

    /**
     * 新增抽奖活动
     */
    @PreAuthorize("@ss.hasPermi('Anime:lotteries:add')")
    @Log(title = "抽奖活动", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ALotteries aLotteries)
    {
        return toAjax(aLotteriesService.insertALotteries(aLotteries));
    }

    /**
     * 修改抽奖活动
     */
    @PreAuthorize("@ss.hasPermi('Anime:lotteries:edit')")
    @Log(title = "抽奖活动", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ALotteries aLotteries)
    {
        return toAjax(aLotteriesService.updateALotteries(aLotteries));
    }

    /**
     * 删除抽奖活动
     */
    @PreAuthorize("@ss.hasPermi('Anime:lotteries:remove')")
    @Log(title = "抽奖活动", businessType = BusinessType.DELETE)
	@DeleteMapping("/{lotteryIds}")
    public AjaxResult remove(@PathVariable Long[] lotteryIds)
    {
        return toAjax(aLotteriesService.deleteALotteriesByLotteryIds(lotteryIds));
    }

    /**
     * 导出抽奖活动列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:lotteries:export')")
    @Log(title = "抽奖活动", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, ALotteries aLotteries)
    {
        List<ALotteries> list = aLotteriesService.selectALotteriesList(aLotteries);
        List<ALotteriesExcel> excelList = new ArrayList<>();
        for (ALotteries item : list) {
            ALotteriesExcel excel = new ALotteriesExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "抽奖活动数据", "抽奖列表", ALotteriesExcel.class, excelList);
    }
}
