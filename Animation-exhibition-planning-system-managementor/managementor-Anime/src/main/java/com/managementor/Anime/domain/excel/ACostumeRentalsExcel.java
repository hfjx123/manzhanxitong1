package com.managementor.Anime.domain.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;

import java.util.Date;

/**
 * 租赁记录EasyExcel导出DTO
 *
 * @author managementor
 * @date 2025-01-05
 */
@HeadRowHeight(25)
@ContentRowHeight(20)
public class ACostumeRentalsExcel {

    @ExcelProperty(value = "租赁编号", index = 0)
    @ColumnWidth(12)
    private Long rentalId;

    @ExcelProperty(value = "服饰ID", index = 1)
    @ColumnWidth(12)
    private String costumeId;

    @ExcelProperty(value = "客户姓名", index = 2)
    @ColumnWidth(15)
    private String uName;

    @ExcelProperty(value = "联系方式", index = 3)
    @ColumnWidth(18)
    private String uPhone;

    @ExcelProperty(value = "租借时间", index = 4)
    @DateTimeFormat("yyyy-MM-dd")
    @ColumnWidth(15)
    private Date rentalTime;

    @ExcelProperty(value = "归还时间", index = 5)
    @DateTimeFormat("yyyy-MM-dd")
    @ColumnWidth(15)
    private Date returnTime;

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

    public ACostumeRentalsExcel() {
    }

    public Long getRentalId() {
        return rentalId;
    }

    public void setRentalId(Long rentalId) {
        this.rentalId = rentalId;
    }

    public String getCostumeId() {
        return costumeId;
    }

    public void setCostumeId(String costumeId) {
        this.costumeId = costumeId;
    }

    public String getuName() {
        return uName;
    }

    public void setuName(String uName) {
        this.uName = uName;
    }

    public String getuPhone() {
        return uPhone;
    }

    public void setuPhone(String uPhone) {
        this.uPhone = uPhone;
    }

    public Date getRentalTime() {
        return rentalTime;
    }

    public void setRentalTime(Date rentalTime) {
        this.rentalTime = rentalTime;
    }

    public Date getReturnTime() {
        return returnTime;
    }

    public void setReturnTime(Date returnTime) {
        this.returnTime = returnTime;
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
