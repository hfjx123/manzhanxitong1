package com.authguard.usersystem.service;

import com.authguard.usersystem.entity.Feedback;

import java.util.List;

public interface FeedbackService {
    List<Feedback> findByUserId(Long uId);
    Feedback findById(Long id);
    int createFeedback(Feedback feedback);
    int updateFeedback(Feedback feedback);
}