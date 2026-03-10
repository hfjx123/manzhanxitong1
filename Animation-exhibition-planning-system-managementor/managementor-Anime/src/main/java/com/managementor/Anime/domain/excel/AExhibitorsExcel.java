package com.managementor.Anime.domain.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;

import java.util.Date;

/**
 * 参展商信息EasyExcel导出DTO
 *
 * @author managementor
 * @date 2025-01-05
 */
@HeadRowHeight(25)
@ContentRowHeight(20)
public class AExhibitorsExcel {

    @ExcelProperty(value = "参展商编号", index = 0)
    @ColumnWidth(12)
    private Long exhibitorId;

    @ExcelProperty(value = "用户ID", index = 1)
    @ColumnWidth(15)
    private String uId;

    @ExcelProperty(value = "公司名称", index = 2)
    @ColumnWidth(25)
    private String companyName;

    @ExcelProperty(value = "联系人", index = 3)
    @ColumnWidth(15)
    private String contactPerson;

    @ExcelProperty(value = "联系电话", index = 4)
    @ColumnWidth(18)
    private String contactPhone;

    @ExcelProperty(value = "参展商简介", index = 5)
    @ColumnWidth(35)
    private String description;

    @ExcelProperty(value = "状态", index = 6)
    @ColumnWidth(10)
    private Long status;

    @ExcelProperty(value = "创建时间", index = 7)
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    @ColumnWidth(22)
    private Date createTime;

    @ExcelProperty(value = "备注", index = 8)
    @ColumnWidth(25)
    private String remark;

    public AExhibitorsExcel() {
    }

    public Long getExhibitorId() {
        return exhibitorId;
    }

    public void setExhibitorId(Long exhibitorId) {
        this.exhibitorId = exhibitorId;
    }

    public String getuId() {
        return uId;
    }

    public void setuId(String uId) {
        this.uId = uId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getStatus() {
        return status;
    }

    public void setStatus(Long status) {
        this.status = status;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
