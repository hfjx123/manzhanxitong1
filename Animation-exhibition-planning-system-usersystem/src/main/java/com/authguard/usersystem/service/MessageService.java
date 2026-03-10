package com.authguard.usersystem.service;

import com.authguard.usersystem.entity.Message;

public interface MessageService {
    Message getMessageByAccountId(Long accountId);
    boolean updateOrInsertMessage(Message message);
}