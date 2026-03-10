package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.UsMessageMapper;
import com.managementor.Anime.domain.UsMessage;
import com.managementor.Anime.service.IUsMessageService;

/**
 * 用户信息Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class UsMessageServiceImpl implements IUsMessageService 
{
    @Autowired
    private UsMessageMapper usMessageMapper;

    /**
     * 查询用户信息
     * 
     * @param messageId 用户信息主键
     * @return 用户信息
     */
    @Override
    public UsMessage selectUsMessageByMessageId(Long messageId)
    {
        return usMessageMapper.selectUsMessageByMessageId(messageId);
    }

    /**
     * 查询用户信息列表
     * 
     * @param usMessage 用户信息
     * @return 用户信息
     */
    @Override
    public List<UsMessage> selectUsMessageList(UsMessage usMessage)
    {
        return usMessageMapper.selectUsMessageList(usMessage);
    }

    /**
     * 新增用户信息
     * 
     * @param usMessage 用户信息
     * @return 结果
     */
    @Override
    public int insertUsMessage(UsMessage usMessage)
    {
        usMessage.setCreateTime(DateUtils.getNowDate());
        return usMessageMapper.insertUsMessage(usMessage);
    }

    /**
     * 修改用户信息
     * 
     * @param usMessage 用户信息
     * @return 结果
     */
    @Override
    public int updateUsMessage(UsMessage usMessage)
    {
        usMessage.setUpdateTime(DateUtils.getNowDate());
        return usMessageMapper.updateUsMessage(usMessage);
    }

    /**
     * 批量删除用户信息
     * 
     * @param messageIds 需要删除的用户信息主键
     * @return 结果
     */
    @Override
    public int deleteUsMessageByMessageIds(Long[] messageIds)
    {
        return usMessageMapper.deleteUsMessageByMessageIds(messageIds);
    }

    /**
     * 删除用户信息信息
     * 
     * @param messageId 用户信息主键
     * @return 结果
     */
    @Override
    public int deleteUsMessageByMessageId(Long messageId)
    {
        return usMessageMapper.deleteUsMessageByMessageId(messageId);
    }
}
