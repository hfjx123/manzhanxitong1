package com.managementor.web.controller.Anime;

import com.managementor.Anime.domain.UsAccount;
import com.managementor.Anime.domain.excel.UsAccountExcel;
import com.managementor.Anime.service.IUsAccountService;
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
 * 用户账号Controller
 * 
 * @author managementor
 * @date 2025-04-22
 */
@RestController
@RequestMapping("/Anime/account")
public class UsAccountController extends BaseController
{
    @Autowired
    private IUsAccountService usAccountService;

    /**
     * 查询用户账号列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:account:list')")
    @GetMapping("/list")
    public TableDataInfo list(UsAccount usAccount)
    {
        startPage();
        List<UsAccount> list = usAccountService.selectUsAccountList(usAccount);
        return getDataTable(list);
    }

    /**
     * 导出用户账号列表
     */
    @PreAuthorize("@ss.hasPermi('Anime:account:export')")
    @Log(title = "用户账号", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UsAccount usAccount)
    {
        List<UsAccount> list = usAccountService.selectUsAccountList(usAccount);
        ExcelUtil<UsAccount> util = new ExcelUtil<UsAccount>(UsAccount.class);
        util.exportExcel(response, list, "用户账号数据");
    }

    /**
     * 导出用户账号列表（EasyExcel高性能导出）
     */
    @PreAuthorize("@ss.hasPermi('Anime:account:export')")
    @Log(title = "用户账号", businessType = BusinessType.EXPORT)
    @PostMapping("/exportEasyExcel")
    public void exportEasyExcel(HttpServletResponse response, UsAccount usAccount)
    {
        List<UsAccount> list = usAccountService.selectUsAccountList(usAccount);
        List<UsAccountExcel> excelList = new ArrayList<>();
        for (UsAccount item : list) {
            UsAccountExcel excel = new UsAccountExcel();
            BeanUtils.copyProperties(item, excel);
            excelList.add(excel);
        }
        EasyExcelUtil.exportExcel(response, "用户账号数据", "用户账号列表", UsAccountExcel.class, excelList);
    }

    /**
     * 获取用户账号详细信息
     */
    @PreAuthorize("@ss.hasPermi('Anime:account:query')")
    @GetMapping(value = "/{accountId}")
    public AjaxResult getInfo(@PathVariable("accountId") Long accountId)
    {
        return success(usAccountService.selectUsAccountByAccountId(accountId));
    }

    /**
     * 新增用户账号
     */
    @PreAuthorize("@ss.hasPermi('Anime:account:add')")
    @Log(title = "用户账号", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UsAccount usAccount)
    {
        return toAjax(usAccountService.insertUsAccount(usAccount));
    }

    /**
     * 修改用户账号
     */
    @PreAuthorize("@ss.hasPermi('Anime:account:edit')")
    @Log(title = "用户账号", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UsAccount usAccount)
    {
        return toAjax(usAccountService.updateUsAccount(usAccount));
    }

    /**
     * 删除用户账号
     */
    @PreAuthorize("@ss.hasPermi('Anime:account:remove')")
    @Log(title = "用户账号", businessType = BusinessType.DELETE)
	@DeleteMapping("/{accountIds}")
    public AjaxResult remove(@PathVariable Long[] accountIds)
    {
        return toAjax(usAccountService.deleteUsAccountByAccountIds(accountIds));
    }
}
