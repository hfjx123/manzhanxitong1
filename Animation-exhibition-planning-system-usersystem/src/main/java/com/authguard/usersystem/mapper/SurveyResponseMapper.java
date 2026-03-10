package com.authguard.usersystem.mapper;

import com.authguard.usersystem.entity.SurveyResponse;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SurveyResponseMapper {

    int insertSurveyResponse(SurveyResponse surveyResponse);

    List<SurveyResponse> selectByUserId(String uId);
}