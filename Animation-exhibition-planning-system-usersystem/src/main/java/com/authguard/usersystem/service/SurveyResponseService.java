package com.authguard.usersystem.service;

import com.authguard.usersystem.entity.SurveyResponse;

import java.util.List;

public interface SurveyResponseService {

    SurveyResponse createSurveyResponse(SurveyResponse surveyResponse);

    List<SurveyResponse> findByUserId(String uId);
}