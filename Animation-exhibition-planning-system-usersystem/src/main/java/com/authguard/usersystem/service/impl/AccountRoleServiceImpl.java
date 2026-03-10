package com.authguard.usersystem.service.impl;

import com.authguard.usersystem.entity.AccountRole;
import com.authguard.usersystem.mapper.AccountRoleMapper;
import com.authguard.usersystem.service.AccountRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountRoleServiceImpl implements AccountRoleService {
    @Autowired
    private AccountRoleMapper accountRoleMapper;

    @Override
    public void assignRoleToAccount(Long accountId, Long roleId) {
        AccountRole accountRole = new AccountRole();
        accountRole.setAccountId(accountId);
        accountRole.setRoleId(roleId);
        accountRoleMapper.insert(accountRole);
    }

    @Override
    public List<AccountRole> getRolesByAccountId(Long accountId) {
        return accountRoleMapper.selectByAccountId(accountId);
    }
}