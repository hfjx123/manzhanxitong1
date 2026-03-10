package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.UsRoles;
import com.managementor.Anime.domain.excel.UsRolesExcel;
import com.managementor.Anime.service.IUsRolesService;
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
 * 角色管理Controller
 * 
 * @author managementor
 * @date 2025-04-23
 */
@RestController
@RequestMapping("/Anime/roles")
public class UsRolesController extends BaseController
{
    @Autowired
    private IUsRolesService usRolesService;

    /**
     * 查询角色管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:roles:list')")
    @GetMapping("/list")
    public TableDataInfo list(UsRoles usRoles)
    {
        startPage();
        List<UsRoles> list = usRolesService.selectUsRolesList(usRoles);
        return getDataTable(list);
    }

    /**
     * 导出角色管理列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:roles:export')")
    @Log(title = "角色管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UsRoles usRoles)
    {
        List<UsRoles> list = usRolesService.selectUsRolesList(usRoles);
        ExcelUtil<UsRoles> util = new ExcelUtil<UsRoles>(UsRoles.class);
        util.exportExcel(response, list, "角色管理数据");
    }

    /**
     * 导出角色管理列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:roles:export')")
    @Log(title = "角色管理", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, UsRoles usRoles)
    {
        List<UsRoles> list = usRolesService.selectUsRolesList(usRoles);
        List<UsRolesExcel> excelList = new ArrayList<>();
        for (UsRoles item : list) {
            UsRolesExcel excel = new UsRolesExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "角色管理数据", "角色列表", UsRolesExcel.class, excelList);
    }

    /**
     * 获取角色管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:roles:query')")
    @GetMapping(value = "/{roleId}")
    public AjaxResult getInfo(@PathVariable("roleId") Long roleId)
    {
        return success(usRolesService.selectUsRolesByRoleId(roleId));
    }

    /**
     * 新增角色管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:roles:add')")
    @Log(title = "角色管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UsRoles usRoles)
    {
        return toAjax(usRolesService.insertUsRoles(usRoles));
    }

    /**
     * 修改角色管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:roles:edit')")
    @Log(title = "角色管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UsRoles usRoles)
    {
        return toAjax(usRolesService.updateUsRoles(usRoles));
    }

    /**
     * 删除角色管理
     */
    @PreAuthorize("@ss.hasPermi('Anime:roles:remove')")
    @Log(title = "角色管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{roleIds}")
    public AjaxResult remove(@PathVariable Long[] roleIds)
    {
        return toAjax(usRolesService.deleteUsRolesByRoleIds(roleIds));
    }
}
