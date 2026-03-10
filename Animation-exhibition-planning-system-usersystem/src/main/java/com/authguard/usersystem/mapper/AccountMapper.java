package com.authguard.usersystem.mapper;

import com.authguard.usersystem.entity.Account;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AccountMapper {
    void insertUser(Account account);
    Account findByAccount(String accountName);
    int updatePassword(String accountName, String newPassword);
}