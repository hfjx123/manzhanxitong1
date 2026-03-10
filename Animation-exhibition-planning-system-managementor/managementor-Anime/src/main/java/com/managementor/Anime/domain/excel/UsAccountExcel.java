package com.managementor.Anime.domain.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;

import java.util.Date;

/**
 * 用户账号EasyExcel导出DTO
 *
 * @author managementor
 * @date 2025-01-05
 */
@HeadRowHeight(25)
@ContentRowHeight(20)
public class UsAccountExcel {

    @ExcelProperty(value = "账号ID", index = 0)
    @ColumnWidth(12)
    private Long accountId;

    @ExcelProperty(value = "账号名称", index = 1)
    @ColumnWidth(20)
    private String accountName;

    @ExcelProperty(value = "账号状态", index = 2)
    @ColumnWidth(12)
    private String status;

    @ExcelProperty(value = "创建时间", index = 3)
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    @ColumnWidth(22)
    private Date createTime;

    @ExcelProperty(value = "更新时间", index = 4)
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    @ColumnWidth(22)
    private Date updateTime;

    public UsAccountExcel() {
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
}
