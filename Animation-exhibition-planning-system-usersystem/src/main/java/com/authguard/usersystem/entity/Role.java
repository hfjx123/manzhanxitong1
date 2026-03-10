package com.authguard.usersystem.entity;

import lombok.Data;

import java.util.Date;

@Data
public class Role {
    private Long roleId;        // 角色ID
    private String roleName;    // 角色名称
    private String roleKey;     // 角色权限标识
    private String status;      // 状态（0正常 1停用）
    private Date createTime;    // 创建时间
    private Date updateTime;    // 更新时间
    private String remark;      // 备注
}