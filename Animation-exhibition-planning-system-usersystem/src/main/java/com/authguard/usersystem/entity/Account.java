package com.authguard.usersystem.entity;

import lombok.Data;

import java.util.Date;

@Data
public class Account {
    private Long accountId;         // 账号ID
    private String accountName;     // 账号名称
    private String accountPassword; // 账号密码
    private String status;          // 状态
    private String createBy;        // 创建者
    private Date createTime;        // 创建时间
    private String updateBy;        // 更新者
    private Date updateTime;        // 更新时间
}