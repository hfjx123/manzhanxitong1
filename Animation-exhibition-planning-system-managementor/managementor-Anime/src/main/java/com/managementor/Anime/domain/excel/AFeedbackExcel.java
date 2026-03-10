package com.managementor.Anime.domain.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;

import java.util.Date;

/**
 * 投诉建议EasyExcel导出DTO
 *
 * @author managementor
 * @date 2025-01-05
 */
@HeadRowHeight(25)
@ContentRowHeight(20)
public class AFeedbackExcel {

    @ExcelProperty(value = "编号", index = 0)
    @ColumnWidth(12)
    private Long id;

    @ExcelProperty(value = "用户ID", index = 1)
    @ColumnWidth(12)
    private Long uId;

    @ExcelProperty(value = "联系信息", index = 2)
    @ColumnWidth(20)
    private String client;

    @ExcelProperty(value = "反馈内容", index = 3)
    @ColumnWidth(35)
    private String intro;

    @ExcelProperty(value = "回复内容", index = 4)
    @ColumnWidth(35)
    private String recover;

    @ExcelProperty(value = "状态", index = 5)
    @ColumnWidth(10)
    private Long status;

    @ExcelProperty(value = "创建时间", index = 6)
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    @ColumnWidth(22)
    private Date createTime;

    public AFeedbackExcel() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getuId() {
        return uId;
    }

    public void setuId(Long uId) {
        this.uId = uId;
    }

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public String getIntro() {
        return intro;
    }

    public void setIntro(String intro) {
        this.intro = intro;
    }

    public String getRecover() {
        return recover;
    }

    public void setRecover(String recover) {
        this.recover = recover;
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
}
