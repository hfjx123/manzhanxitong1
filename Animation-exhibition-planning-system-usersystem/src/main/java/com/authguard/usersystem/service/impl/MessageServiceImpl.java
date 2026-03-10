package com.authguard.usersystem.service.impl;

import com.authguard.usersystem.entity.Message;
import com.authguard.usersystem.mapper.MessageMapper;
import com.authguard.usersystem.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MessageServiceImpl implements MessageService {

    @Autowired
    private MessageMapper messageMapper;

    @Override
    public Message getMessageByAccountId(Long accountId) {
        return messageMapper.selectByAccountId(accountId);
    }

    @Override
    public boolean updateOrInsertMessage(Message message) {
        System.out.println("更新前的 Message: " + message);

        // 先查询是否存在记录
        Message existingMessage = messageMapper.selectByAccountId(message.getAccountId());

        if (existingMessage != null) {
            // 更新
            message.setMessageId(existingMessage.getMessageId());
            return messageMapper.updateMessage(message) > 0;
        } else {
            // 插入
            return messageMapper.insertMessage(message) > 0;
        }
    }
}