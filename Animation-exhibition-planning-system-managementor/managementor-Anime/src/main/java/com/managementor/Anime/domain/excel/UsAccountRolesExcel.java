package com.managementor.Anime.domain.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;

/**
 * 用户角色关联EasyExcel导出DTO
 *
 * @author managementor
 * @date 2025-01-05
 */
@HeadRowHeight(25)
@ContentRowHeight(20)
public class UsAccountRolesExcel {

    @ExcelProperty(value = "主键ID", index = 0)
    @ColumnWidth(12)
    private Long id;

    @ExcelProperty(value = "账号ID", index = 1)
    @ColumnWidth(12)
    private Long accountId;

    @ExcelProperty(value = "角色ID", index = 2)
    @ColumnWidth(12)
    private Long roleId;

    public UsAccountRolesExcel() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }
}
