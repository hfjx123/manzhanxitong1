package com.authguard.usersystem.mapper;

import com.authguard.usersystem.entity.Competition;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CompetitionMapper {
    List<Competition> selectAllCompetitions();
}