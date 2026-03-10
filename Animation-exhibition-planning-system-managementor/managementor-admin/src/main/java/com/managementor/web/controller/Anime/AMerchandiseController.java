package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.AMerchandise;
import com.managementor.Anime.domain.excel.AMerchandiseExcel;
import com.managementor.Anime.service.IAMerchandiseService;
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
 * 动漫周边Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/merchandise")
public class AMerchandiseController extends BaseController
{
    @Autowired
    private IAMerchandiseService aMerchandiseService;

    /**
     * 查询动漫周边列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:merchandise:list')")
    @GetMapping("/list")
    public TableDataInfo list(AMerchandise aMerchandise)
    {
        startPage();
        List<AMerchandise> list = aMerchandiseService.selectAMerchandiseList(aMerchandise);
        return getDataTable(list);
    }

    /**
     * 导出动漫周边列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:merchandise:export')")
    @Log(title = "动漫周边", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AMerchandise aMerchandise)
    {
        List<AMerchandise> list = aMerchandiseService.selectAMerchandiseList(aMerchandise);
        ExcelUtil<AMerchandise> util = new ExcelUtil<AMerchandise>(AMerchandise.class);
        util.exportExcel(response, list, "动漫周边数据");
    }

    /**
     * 获取动漫周边详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:merchandise:query')")
    @GetMapping(value = "/{merchId}")
    public AjaxResult getInfo(@PathVariable("merchId") Long merchId)
    {
        return success(aMerchandiseService.selectAMerchandiseByMerchId(merchId));
    }

    /**
     * 新增动漫周边
     */
    @PreAuthorize("@ss.hasPermi('Anime:merchandise:add')")
    @Log(title = "动漫周边", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AMerchandise aMerchandise)
    {
        return toAjax(aMerchandiseService.insertAMerchandise(aMerchandise));
    }

    /**
     * 修改动漫周边
     */
    @PreAuthorize("@ss.hasPermi('Anime:merchandise:edit')")
    @Log(title = "动漫周边", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AMerchandise aMerchandise)
    {
        return toAjax(aMerchandiseService.updateAMerchandise(aMerchandise));
    }

    /**
     * 删除动漫周边
     */
    @PreAuthorize("@ss.hasPermi('Anime:merchandise:remove')")
    @Log(title = "动漫周边", businessType = BusinessType.DELETE)
	@DeleteMapping("/{merchIds}")
    public AjaxResult remove(@PathVariable Long[] merchIds)
    {
        return toAjax(aMerchandiseService.deleteAMerchandiseByMerchIds(merchIds));
    }

    /**
     * 导出动漫周边列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:merchandise:export')")
    @Log(title = "动漫周边", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, AMerchandise aMerchandise)
    {
        List<AMerchandise> list = aMerchandiseService.selectAMerchandiseList(aMerchandise);
        List<AMerchandiseExcel> excelList = new ArrayList<>();
        for (AMerchandise item : list) {
            AMerchandiseExcel excel = new AMerchandiseExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "动漫周边数据", "周边列表", AMerchandiseExcel.class, excelList);
    }
}
