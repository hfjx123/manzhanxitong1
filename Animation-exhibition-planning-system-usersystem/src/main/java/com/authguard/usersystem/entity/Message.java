package com.authguard.usersystem.entity;

import lombok.Data;

import java.util.Date;

@Data
public class Message {
    private Long messageId;         // 信息ID
    private Long accountId;         // 账号ID
    private String messageName;     // 姓名
    private Long messageAge;       // 年龄
    private String messageSex;     // 性别
    private String messageAddress; // 地址
    private String createBy;        // 创建者
    private Date createTime;        // 创建时间
    private String updateBy;        // 更新者
    private Date updateTime;        // 更新时间
}