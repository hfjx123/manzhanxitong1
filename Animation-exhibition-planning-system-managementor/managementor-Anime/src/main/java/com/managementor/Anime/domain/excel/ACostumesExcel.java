package com.managementor.Anime.domain.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 动漫服饰EasyExcel导出DTO
 *
 * @author managementor
 * @date 2025-01-05
 */
@HeadRowHeight(25)
@ContentRowHeight(20)
public class ACostumesExcel {

    @ExcelProperty(value = "服饰编号", index = 0)
    @ColumnWidth(12)
    private Long costumeId;

    @ExcelProperty(value = "名字", index = 1)
    @ColumnWidth(20)
    private String name;

    @ExcelProperty(value = "分类", index = 2)
    @ColumnWidth(15)
    private String category;

    @ExcelProperty(value = "描述", index = 3)
    @ColumnWidth(30)
    private String description;

    @ExcelProperty(value = "租赁费用", index = 4)
    @ColumnWidth(12)
    private BigDecimal rentalFee;

    @ExcelProperty(value = "状态", index = 5)
    @ColumnWidth(10)
    private Long status;

    @ExcelProperty(value = "创建时间", index = 6)
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    @ColumnWidth(22)
    private Date createTime;

    @ExcelProperty(value = "备注", index = 7)
    @ColumnWidth(25)
    private String remark;

    public ACostumesExcel() {
    }

    public Long getCostumeId() {
        return costumeId;
    }

    public void setCostumeId(Long costumeId) {
        this.costumeId = costumeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getRentalFee() {
        return rentalFee;
    }

    public void setRentalFee(BigDecimal rentalFee) {
        this.rentalFee = rentalFee;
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
