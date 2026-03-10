package com.authguard.usersystem.mapper;

import com.authguard.usersystem.entity.Message;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MessageMapper {
    // 根据 accountId 查询用户信息
    Message selectByAccountId(Long accountId);

    // 更新用户信息
    int updateMessage(Message message);

    // 插入用户信息
    int insertMessage(Message message);
}