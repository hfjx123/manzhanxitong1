package com.authguard.usersystem.service.impl;

import com.authguard.usersystem.entity.Feedback;
import com.authguard.usersystem.mapper.FeedbackMapper;
import com.authguard.usersystem.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedbackServiceImpl implements FeedbackService {

    @Autowired
    private FeedbackMapper feedbackMapper;

    @Override
    public List<Feedback> findByUserId(Long uId) {
        return feedbackMapper.findByUserId(uId);
    }

    @Override
    public Feedback findById(Long id) {
        return feedbackMapper.findById(id);
    }

    @Override
    public int createFeedback(Feedback feedback) {
        return feedbackMapper.insert(feedback);
    }

    @Override
    public int updateFeedback(Feedback feedback) {
        return feedbackMapper.update(feedback);
    }
}