package com.authguard.usersystem.service.impl;

import com.authguard.usersystem.entity.Account;
import com.authguard.usersystem.entity.AccountRole;
import com.authguard.usersystem.mapper.AccountMapper;
import com.authguard.usersystem.service.AccountRoleService;
import com.authguard.usersystem.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountMapper accountMapper;

    @Autowired
    private AccountRoleService accountRoleService;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public void register(Account account, Long roleId) {
        if (accountMapper.findByAccount(account.getAccountName()) != null) {
            throw new RuntimeException("用户已存在");
        }

        String encryptedPassword = passwordEncoder.encode(account.getAccountPassword());
        account.setAccountPassword(encryptedPassword);
        accountMapper.insertUser(account);

        if (roleId == null) {
            roleId = 1L; // 默认普通用户角色
        }
        accountRoleService.assignRoleToAccount(account.getAccountId(), roleId);
    }

    @Override
    public Account login(String accountName, String password) {
        Account account = accountMapper.findByAccount(accountName);
        if (account == null) {
            throw new RuntimeException("用户名或密码错误");
        }

        if (!passwordEncoder.matches(password, account.getAccountPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }

        return account;
    }

    @Override
    public Account getUserByAccount(String accountName) {
        return accountMapper.findByAccount(accountName);
    }

    @Override
    public boolean updatePassword(String accountName, String oldPassword, String newPassword) {
        Account account = accountMapper.findByAccount(accountName);
        if (account == null) {
            throw new RuntimeException("用户不存在");
        }

        if (!passwordEncoder.matches(oldPassword, account.getAccountPassword())) {
            throw new RuntimeException("旧密码错误");
        }

        String encryptedNewPassword = passwordEncoder.encode(newPassword);
        return accountMapper.updatePassword(accountName, encryptedNewPassword) > 0;
    }

    @Override
    public List<AccountRole> getRolesByAccountId(Long accountId) {
        return accountRoleService.getRolesByAccountId(accountId);
    }
}