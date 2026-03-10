package com.authguard.usersystem.service.impl;

import com.authguard.usersystem.entity.SurveyResponse;
import com.authguard.usersystem.mapper.SurveyResponseMapper;
import com.authguard.usersystem.service.SurveyResponseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SurveyResponseServiceImpl implements SurveyResponseService {

    @Autowired
    private SurveyResponseMapper surveyResponseMapper;

    @Override
    public SurveyResponse createSurveyResponse(SurveyResponse surveyResponse) {
        surveyResponseMapper.insertSurveyResponse(surveyResponse);
        return surveyResponse;
    }

    @Override
    public List<SurveyResponse> findByUserId(String uId) {
        return surveyResponseMapper.selectByUserId(uId);
    }
}