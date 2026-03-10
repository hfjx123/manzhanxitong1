package com.authguard.usersystem.entity;

import lombok.Data;

@Data
public class AccountRole {
    private Long id;           // 主键ID
    private Long accountId;    // 账号ID
    private Long roleId;       // 角色ID
}