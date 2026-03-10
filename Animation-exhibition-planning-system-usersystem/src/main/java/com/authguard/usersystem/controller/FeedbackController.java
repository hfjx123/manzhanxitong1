package com.authguard.usersystem.controller;

import com.authguard.usersystem.entity.Feedback;
import com.authguard.usersystem.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    // 根据用户 ID 查询反馈
    @GetMapping("/user/{uId}")
    public List<Feedback> getFeedbackByUserId(@PathVariable Long uId) {
        return feedbackService.findByUserId(uId);
    }

    // 新建反馈（状态固定为 0）
    @PostMapping
    public String createFeedback(@RequestBody Feedback feedback) {
        feedback.setStatus(0L); // 状态固定为 0
        feedback.setCreateTime(new java.util.Date());
        feedback.setCreateBy("system"); // 假设创建者为 system，可根据实际需求修改
        int result = feedbackService.createFeedback(feedback);
        return result > 0 ? "新建反馈成功" : "新建反馈失败";
    }

    // 根据 ID 修改反馈
    @PutMapping("/{id}")
    public String updateFeedback(@PathVariable Long id, @RequestBody Feedback feedback) {
        Feedback existingFeedback = feedbackService.findById(id);
        if (existingFeedback == null) {
            return "反馈不存在";
        }
        feedback.setId(id);
        feedback.setUpdateTime(new java.util.Date());
        feedback.setUpdateBy("system"); // 假设更新者为 system，可根据实际需求修改
        int result = feedbackService.updateFeedback(feedback);
        return result > 0 ? "修改反馈成功" : "修改反馈失败";
    }
}