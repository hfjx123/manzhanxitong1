package com.authguard.usersystem.mapper;

import com.authguard.usersystem.entity.Survey;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SurveyMapper {

    List<Survey> findAllByStatusZero();

    Survey findById(Long id);
}