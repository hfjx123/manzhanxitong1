package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.UsAccountMapper;
import com.managementor.Anime.domain.UsAccount;
import com.managementor.Anime.service.IUsAccountService;

/**
 * 用户账号Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class UsAccountServiceImpl implements IUsAccountService 
{
    @Autowired
    private UsAccountMapper usAccountMapper;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    /**
     * 查询用户账号
     * 
     * @param accountId 用户账号主键
     * @return 用户账号
     */
    @Override
    public UsAccount selectUsAccountByAccountId(Long accountId)
    {
        return usAccountMapper.selectUsAccountByAccountId(accountId);
    }

    /**
     * 查询用户账号列表
     * 
     * @param usAccount 用户账号
     * @return 用户账号
     */
    @Override
    public List<UsAccount> selectUsAccountList(UsAccount usAccount)
    {
        return usAccountMapper.selectUsAccountList(usAccount);
    }

    /**
     * 新增用户账号
     * 
     * @param usAccount 用户账号
     * @return 结果
     */
    @Override
    public int insertUsAccount(UsAccount usAccount)
    {
        usAccount.setCreateTime(DateUtils.getNowDate());
        return usAccountMapper.insertUsAccount(usAccount);
    }

    /**
     * 修改用户账号
     * 
     * @param usAccount 用户账号
     * @return 结果
     */
    @Override
    public int updateUsAccount(UsAccount usAccount)
    {
        // 验证用户存在
        UsAccount existingAccount = usAccountMapper.selectUsAccountByAccountId(usAccount.getAccountId());
        if (existingAccount == null) {
            throw new RuntimeException("用户不存在");
        }

        // 如果提供了新密码，进行加密
        if (usAccount.getAccountPassword() != null && !usAccount.getAccountPassword().isEmpty()) {
            String encryptedPassword = passwordEncoder.encode(usAccount.getAccountPassword());
            usAccount.setAccountPassword(encryptedPassword);
        } else {
            // 保留原密码
            usAccount.setAccountPassword(existingAccount.getAccountPassword());
        }

        usAccount.setUpdateTime(DateUtils.getNowDate());
        return usAccountMapper.updateUsAccount(usAccount);
    }
    /**
     * 批量删除用户账号
     * 
     * @param accountIds 需要删除的用户账号主键
     * @return 结果
     */
    @Override
    public int deleteUsAccountByAccountIds(Long[] accountIds)
    {
        return usAccountMapper.deleteUsAccountByAccountIds(accountIds);
    }

    /**
     * 删除用户账号信息
     * 
     * @param accountId 用户账号主键
     * @return 结果
     */
    @Override
    public int deleteUsAccountByAccountId(Long accountId)
    {
        return usAccountMapper.deleteUsAccountByAccountId(accountId);
    }
}
