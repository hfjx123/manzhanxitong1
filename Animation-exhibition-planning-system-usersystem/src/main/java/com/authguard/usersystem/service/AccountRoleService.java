package com.authguard.usersystem.service;

import com.authguard.usersystem.entity.AccountRole;

import java.util.List;

public interface AccountRoleService {
    void assignRoleToAccount(Long accountId, Long roleId);

    // 根据 accountId 查询用户的所有角色
    List<AccountRole> getRolesByAccountId(Long accountId);
}