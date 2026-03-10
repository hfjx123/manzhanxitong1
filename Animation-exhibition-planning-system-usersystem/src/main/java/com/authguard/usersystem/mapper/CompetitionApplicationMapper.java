package com.authguard.usersystem.mapper;

import com.authguard.usersystem.entity.CompetitionApplication;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CompetitionApplicationMapper {
    int insertCompetitionApplication(CompetitionApplication application);
    List<CompetitionApplication> selectByUserId(@Param("uId") Long uId);
    int updateCompetitionApplicationById(CompetitionApplication application);
}