package com.authguard.usersystem.service;

import com.authguard.usersystem.entity.Role;

import java.util.List;

public interface RoleService {
    Role getRoleById(Long roleId);
    // 查询所有角色
    List<Role> getAllRoles();
}