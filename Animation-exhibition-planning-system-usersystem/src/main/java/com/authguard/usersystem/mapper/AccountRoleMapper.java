package com.authguard.usersystem.mapper;

import com.authguard.usersystem.entity.AccountRole;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AccountRoleMapper {
    int insert(AccountRole accountRole);

    // 根据 accountId 查询用户的所有角色
    List<AccountRole> selectByAccountId(Long accountId);
}