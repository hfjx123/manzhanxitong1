package com.managementor.Anime.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.UsAccountRolesMapper;
import com.managementor.Anime.domain.UsAccountRoles;
import com.managementor.Anime.service.IUsAccountRolesService;

/**
 * 用户角色关联Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-23
 */
@Service
public class UsAccountRolesServiceImpl implements IUsAccountRolesService 
{
    @Autowired
    private UsAccountRolesMapper usAccountRolesMapper;

    /**
     * 查询用户角色关联
     * 
     * @param id 用户角色关联主键
     * @return 用户角色关联
     */
    @Override
    public UsAccountRoles selectUsAccountRolesById(Long id)
    {
        return usAccountRolesMapper.selectUsAccountRolesById(id);
    }

    /**
     * 查询用户角色关联列表
     * 
     * @param usAccountRoles 用户角色关联
     * @return 用户角色关联
     */
    @Override
    public List<UsAccountRoles> selectUsAccountRolesList(UsAccountRoles usAccountRoles)
    {
        return usAccountRolesMapper.selectUsAccountRolesList(usAccountRoles);
    }

    /**
     * 新增用户角色关联
     * 
     * @param usAccountRoles 用户角色关联
     * @return 结果
     */
    @Override
    public int insertUsAccountRoles(UsAccountRoles usAccountRoles)
    {
        return usAccountRolesMapper.insertUsAccountRoles(usAccountRoles);
    }

    /**
     * 修改用户角色关联
     * 
     * @param usAccountRoles 用户角色关联
     * @return 结果
     */
    @Override
    public int updateUsAccountRoles(UsAccountRoles usAccountRoles)
    {
        return usAccountRolesMapper.updateUsAccountRoles(usAccountRoles);
    }

    /**
     * 批量删除用户角色关联
     * 
     * @param ids 需要删除的用户角色关联主键
     * @return 结果
     */
    @Override
    public int deleteUsAccountRolesByIds(Long[] ids)
    {
        return usAccountRolesMapper.deleteUsAccountRolesByIds(ids);
    }

    /**
     * 删除用户角色关联信息
     * 
     * @param id 用户角色关联主键
     * @return 结果
     */
    @Override
    public int deleteUsAccountRolesById(Long id)
    {
        return usAccountRolesMapper.deleteUsAccountRolesById(id);
    }
}
