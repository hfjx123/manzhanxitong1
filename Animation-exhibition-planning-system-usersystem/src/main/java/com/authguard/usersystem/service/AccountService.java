package com.authguard.usersystem.service;

import com.authguard.usersystem.entity.Account;
import com.authguard.usersystem.entity.AccountRole;

import java.util.List;

public interface AccountService {
    void register(Account account, Long roleId); // 修改方法签名，添加 roleId 参数
    Account login(String accountName, String password);
    Account getUserByAccount(String accountName);
    boolean updatePassword(String accountName, String oldPassword, String newPassword);
    List<AccountRole> getRolesByAccountId(Long accountId);
}