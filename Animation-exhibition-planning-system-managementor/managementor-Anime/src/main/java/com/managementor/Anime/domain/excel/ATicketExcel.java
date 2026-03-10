package com.managementor.Anime.domain.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 门票管理EasyExcel导出DTO
 *
 * @author managementor
 * @date 2025-01-05
 */
@HeadRowHeight(25)
@ContentRowHeight(20)
public class ATicketExcel {

    @ExcelProperty(value = "门票编号", index = 0)
    @ColumnWidth(12)
    private Long ticketId;

    @ExcelProperty(value = "门票名称", index = 1)
    @ColumnWidth(20)
    private String name;

    @ExcelProperty(value = "门票类型", index = 2)
    @ColumnWidth(15)
    private String type;

    @ExcelProperty(value = "描述", index = 3)
    @ColumnWidth(30)
    private String description;

    @ExcelProperty(value = "价格", index = 4)
    @ColumnWidth(12)
    private BigDecimal price;

    @ExcelProperty(value = "开始时间", index = 5)
    @DateTimeFormat("yyyy-MM-dd")
    @ColumnWidth(15)
    private Date validStart;

    @ExcelProperty(value = "结束时间", index = 6)
    @DateTimeFormat("yyyy-MM-dd")
    @ColumnWidth(15)
    private Date validEnd;

    @ExcelProperty(value = "数量", index = 7)
    @ColumnWidth(12)
    private String number;

    @ExcelProperty(value = "状态", index = 8)
    @ColumnWidth(10)
    private Long status;

    @ExcelProperty(value = "创建时间", index = 9)
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    @ColumnWidth(22)
    private Date createTime;

    @ExcelProperty(value = "备注", index = 10)
    @ColumnWidth(25)
    private String remark;

    public ATicketExcel() {
    }

    public Long getTicketId() {
        return ticketId;
    }

    public void setTicketId(Long ticketId) {
        this.ticketId = ticketId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Date getValidStart() {
        return validStart;
    }

    public void setValidStart(Date validStart) {
        this.validStart = validStart;
    }

    public Date getValidEnd() {
        return validEnd;
    }

    public void setValidEnd(Date validEnd) {
        this.validEnd = validEnd;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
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
