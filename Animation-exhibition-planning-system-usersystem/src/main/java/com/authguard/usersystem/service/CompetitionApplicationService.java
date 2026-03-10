package com.authguard.usersystem.service;

import com.authguard.usersystem.entity.CompetitionApplication;

import java.util.List;

public interface CompetitionApplicationService {
    CompetitionApplication createCompetitionApplication(CompetitionApplication application);
    List<CompetitionApplication> getApplicationsByUserId(Long uId);
    CompetitionApplication updateCompetitionApplication(Long id, CompetitionApplication application);
}