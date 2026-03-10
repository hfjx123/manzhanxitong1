package com.managementor.Anime.domain.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;

import java.util.Date;

/**
 * 抽奖活动EasyExcel导出DTO
 *
 * @author managementor
 * @date 2025-01-05
 */
@HeadRowHeight(25)
@ContentRowHeight(20)
public class ALotteriesExcel {

    @ExcelProperty(value = "抽奖编号", index = 0)
    @ColumnWidth(12)
    private Long lotteryId;

    @ExcelProperty(value = "抽奖名称", index = 1)
    @ColumnWidth(20)
    private String name;

    @ExcelProperty(value = "抽奖介绍", index = 2)
    @ColumnWidth(30)
    private String description;

    @ExcelProperty(value = "抽奖地点", index = 3)
    @ColumnWidth(20)
    private String location;

    @ExcelProperty(value = "状态", index = 4)
    @ColumnWidth(10)
    private Long status;

    @ExcelProperty(value = "创建时间", index = 5)
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    @ColumnWidth(22)
    private Date createTime;

    @ExcelProperty(value = "备注", index = 6)
    @ColumnWidth(25)
    private String remark;

    public ALotteriesExcel() {
    }

    public Long getLotteryId() {
        return lotteryId;
    }

    public void setLotteryId(Long lotteryId) {
        this.lotteryId = lotteryId;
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

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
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
