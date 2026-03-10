package com.managementor.Anime.domain.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 门票订单EasyExcel导出DTO
 *
 * @author managementor
 * @date 2025-01-05
 */
@HeadRowHeight(25)
@ContentRowHeight(20)
public class ATicketOrdersExcel {

    @ExcelProperty(value = "订单编号", index = 0)
    @ColumnWidth(12)
    private Long orderId;

    @ExcelProperty(value = "用户ID", index = 1)
    @ColumnWidth(12)
    private Long uId;

    @ExcelProperty(value = "门票ID", index = 2)
    @ColumnWidth(12)
    private Long ticketId;

    @ExcelProperty(value = "门票唯一码", index = 3)
    @ColumnWidth(25)
    private String ticketCode;

    @ExcelProperty(value = "购买数量", index = 4)
    @ColumnWidth(12)
    private Long quantity;

    @ExcelProperty(value = "总价", index = 5)
    @ColumnWidth(15)
    private BigDecimal totalPrice;

    @ExcelProperty(value = "用户信息", index = 6)
    @ColumnWidth(20)
    private String client;

    @ExcelProperty(value = "下单时间", index = 7)
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    @ColumnWidth(22)
    private Date orderTime;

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

    public ATicketOrdersExcel() {
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getuId() {
        return uId;
    }

    public void setuId(Long uId) {
        this.uId = uId;
    }

    public Long getTicketId() {
        return ticketId;
    }

    public void setTicketId(Long ticketId) {
        this.ticketId = ticketId;
    }

    public String getTicketCode() {
        return ticketCode;
    }

    public void setTicketCode(String ticketCode) {
        this.ticketCode = ticketCode;
    }

    public Long getQuantity() {
        return quantity;
    }

    public void setQuantity(Long quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public Date getOrderTime() {
        return orderTime;
    }

    public void setOrderTime(Date orderTime) {
        this.orderTime = orderTime;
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
