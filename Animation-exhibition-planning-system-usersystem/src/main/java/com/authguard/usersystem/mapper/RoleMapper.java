package com.authguard.usersystem.mapper;

import com.authguard.usersystem.entity.Role;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface RoleMapper {
    Role selectById(Long roleId);
    List<Role> selectAll();
}