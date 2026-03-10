package com.authguard.usersystem.service.impl;

import com.authguard.usersystem.entity.Role;
import com.authguard.usersystem.mapper.RoleMapper;
import com.authguard.usersystem.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {
    @Autowired
    private RoleMapper roleMapper;

    @Override
    public Role getRoleById(Long roleId) {
        return roleMapper.selectById(roleId);
    }

    @Override
    public List<Role> getAllRoles() {
        return roleMapper.selectAll();
    }
}