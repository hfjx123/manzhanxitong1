package com.authguard.usersystem.controller;

import com.authguard.usersystem.entity.Message;
import com.authguard.usersystem.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/message")
public class MessageController {

    @Autowired
    private MessageService messageService;

    // 🔍 根据账号ID查询用户信息
    @GetMapping("/{accountId}")
    public Message getMessage(@PathVariable("accountId") Long accountId) {
        return messageService.getMessageByAccountId(accountId);
    }

    // ✏️ 更新或插入用户信息
    @PutMapping("/update")
    public String updateMessage(@RequestBody Message message) {
        System.out.println("更新数据：" + message);

        boolean result = messageService.updateOrInsertMessage(message);
        System.out.println("更新或插入 SQL 执行结果：" + result);

        return result ? "更新成功" : "更新失败";
    }
}