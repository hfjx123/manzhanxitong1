package com.authguard.usersystem.service;

import com.authguard.usersystem.entity.Survey;

import java.util.List;

public interface SurveyService {

    List<Survey> findAllByStatusZero();

    Survey findById(Long id);
}