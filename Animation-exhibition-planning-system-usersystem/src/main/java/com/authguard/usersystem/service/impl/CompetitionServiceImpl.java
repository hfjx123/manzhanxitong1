package com.authguard.usersystem.service.impl;

import com.authguard.usersystem.entity.Competition;
import com.authguard.usersystem.mapper.CompetitionMapper;
import com.authguard.usersystem.service.CompetitionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompetitionServiceImpl implements CompetitionService {

    @Autowired
    private CompetitionMapper competitionMapper;

    @Override
    public List<Competition> getAllCompetitions() {
        return competitionMapper.selectAllCompetitions();
    }
}