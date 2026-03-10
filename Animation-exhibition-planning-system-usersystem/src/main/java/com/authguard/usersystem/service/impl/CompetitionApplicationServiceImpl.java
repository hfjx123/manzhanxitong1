package com.authguard.usersystem.service.impl;

import com.authguard.usersystem.entity.CompetitionApplication;
import com.authguard.usersystem.mapper.CompetitionApplicationMapper;
import com.authguard.usersystem.service.CompetitionApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompetitionApplicationServiceImpl implements CompetitionApplicationService {

    @Autowired
    private CompetitionApplicationMapper applicationMapper;

    @Override
    public CompetitionApplication createCompetitionApplication(CompetitionApplication application) {
        // 不再设置 applyTime、status、createTime、updateTime，依赖 XML 的 SQL
        applicationMapper.insertCompetitionApplication(application);
        return application;
    }

    @Override
    public List<CompetitionApplication> getApplicationsByUserId(Long uId) {
        return applicationMapper.selectByUserId(uId);
    }

    @Override
    public CompetitionApplication updateCompetitionApplication(Long id, CompetitionApplication application) {
        application.setApplicationId(id);
        // updateTime 由 XML 的 SQL 固定，updateBy 从请求体获取
        int rows = applicationMapper.updateCompetitionApplicationById(application);
        return rows > 0 ? application : null;
    }
}