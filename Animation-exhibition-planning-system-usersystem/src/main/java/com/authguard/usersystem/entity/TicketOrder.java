package com.authguard.usersystem.entity;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class TicketOrder {
    private Long orderId;
    @JsonProperty("uId")
    private Long uId;
    private Long ticketId;
    private String ticketCode;
    private Long quantity;
    private BigDecimal totalPrice;
    private String client;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    private Date orderTime;
    private Long status;
    private String createBy;
    private Date createTime;
    private String updateBy;
    private Date updateTime;
    private String remark;

    @Override
    public String toString() {
        return "TicketOrder{" +
                "orderId=" + orderId +
                ", uId=" + uId +
                ", ticketId=" + ticketId +
                ", ticketCode='" + ticketCode + '\'' +
                ", quantity=" + quantity +
                ", totalPrice=" + totalPrice +
                ", client='" + client + '\'' +
                ", orderTime=" + orderTime +
                ", status=" + status +
                ", createBy='" + createBy + '\'' +
                ", createTime=" + createTime +
                ", updateBy='" + updateBy + '\'' +
                ", updateTime=" + updateTime +
                ", remark='" + remark + '\'' +
                '}';
    }
}