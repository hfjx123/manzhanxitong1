package com.managementor.common.utils.easyexcel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;

import java.math.BigDecimal;
import java.util.Date;

/**
 * EasyExcel导出数据示例DTO
 * 演示如何使用EasyExcel注解配置导出格式
 *
 * @author managementor
 * @date 2025-01-05
 */
@HeadRowHeight(25)
@ContentRowHeight(20)
public class ExcelExportDemo {

    /**
     * 使用index指定列顺序
     * 使用value指定表头名称
     */
    @ExcelProperty(value = "编号", index = 0)
    @ColumnWidth(10)
    private Long id;

    @ExcelProperty(value = "名称", index = 1)
    @ColumnWidth(20)
    private String name;

    @ExcelProperty(value = "描述", index = 2)
    @ColumnWidth(30)
    private String description;

    @ExcelProperty(value = "金额", index = 3)
    @ColumnWidth(15)
    private BigDecimal amount;

    /**
     * 日期格式化
     */
    @ExcelProperty(value = "创建时间", index = 4)
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    @ColumnWidth(22)
    private Date createTime;

    @ExcelProperty(value = "状态", index = 5)
    @ColumnWidth(10)
    private String status;

    public ExcelExportDemo() {
    }

    public ExcelExportDemo(Long id, String name, String description, BigDecimal amount, Date createTime, String status) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.amount = amount;
        this.createTime = createTime;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
