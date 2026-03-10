package com.authguard.usersystem.service.impl;

import com.authguard.usersystem.entity.Survey;
import com.authguard.usersystem.mapper.SurveyMapper;
import com.authguard.usersystem.service.SurveyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SurveyServiceImpl implements SurveyService {

    @Autowired
    private SurveyMapper surveyMapper;

    @Override
    public List<Survey> findAllByStatusZero() {
        return surveyMapper.findAllByStatusZero();
    }

    @Override
    public Survey findById(Long id) {
        return surveyMapper.findById(id);
    }
}