package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.UsAccountRoles;
import com.managementor.Anime.domain.excel.UsAccountRolesExcel;
import com.managementor.Anime.service.IUsAccountRolesService;
import com.managementor.common.annotation.Log;
import com.managementor.common.core.controller.BaseController;
import com.managementor.common.core.domain.AjaxResult;
import com.managementor.common.core.page.TableDataInfo;
import com.managementor.common.enums.BusinessType;
import com.managementor.common.utils.poi.EasyExcelUtil;
import com.managementor.common.utils.poi.ExcelUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

/**
 * 用户角色关联Controller
 * 
 * @author managementor
 * @date 2025-04-23
 */
@RestController
@RequestMapping("/Anime/roless")
public class UsAccountRolesController extends BaseController
{
    @Autowired
    private IUsAccountRolesService usAccountRolesService;

    /**
     * 查询用户角色关联列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:roless:list')")
    @GetMapping("/list")
    public TableDataInfo list(UsAccountRoles usAccountRoles)
    {
        startPage();
        List<UsAccountRoles> list = usAccountRolesService.selectUsAccountRolesList(usAccountRoles);
        return getDataTable(list);
    }

    /**
     * 导出用户角色关联列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:roless:export')")
    @Log(title = "用户角色关联", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UsAccountRoles usAccountRoles)
    {
        List<UsAccountRoles> list = usAccountRolesService.selectUsAccountRolesList(usAccountRoles);
        ExcelUtil<UsAccountRoles> util = new ExcelUtil<UsAccountRoles>(UsAccountRoles.class);
        util.exportExcel(response, list, "用户角色关联数据");
    }

    /**
     * 导出用户角色关联列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:roless:export')")
    @Log(title = "用户角色关联", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, UsAccountRoles usAccountRoles)
    {
        List<UsAccountRoles> list = usAccountRolesService.selectUsAccountRolesList(usAccountRoles);
        List<UsAccountRolesExcel> excelList = new ArrayList<>();
        for (UsAccountRoles item : list) {
            UsAccountRolesExcel excel = new UsAccountRolesExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "用户角色关联数据", "用户角色关联列表", UsAccountRolesExcel.class, excelList);
    }

    /**
     * 获取用户角色关联详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:roless:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(usAccountRolesService.selectUsAccountRolesById(id));
    }

    /**
     * 新增用户角色关联
     */
    @PreAuthorize("@ss.hasPermi('Anime:roless:add')")
    @Log(title = "用户角色关联", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UsAccountRoles usAccountRoles)
    {
        return toAjax(usAccountRolesService.insertUsAccountRoles(usAccountRoles));
    }

    /**
     * 修改用户角色关联
     */
    @PreAuthorize("@ss.hasPermi('Anime:roless:edit')")
    @Log(title = "用户角色关联", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UsAccountRoles usAccountRoles)
    {
        return toAjax(usAccountRolesService.updateUsAccountRoles(usAccountRoles));
    }

    /**
     * 删除用户角色关联
     */
    @PreAuthorize("@ss.hasPermi('Anime:roless:remove')")
    @Log(title = "用户角色关联", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(usAccountRolesService.deleteUsAccountRolesByIds(ids));
    }
}
