package com.authguard.usersystem.service.impl;

import com.authguard.usersystem.entity.Performance;
import com.authguard.usersystem.mapper.PerformanceMapper;
import com.authguard.usersystem.service.PerformanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PerformanceServiceImpl implements PerformanceService {

    @Autowired
    private PerformanceMapper performanceMapper;

    @Override
    public List<Performance> getAvailablePerformances() {
        return performanceMapper.selectAvailablePerformances();
    }

    @Override
    public Performance getPerformanceById(Long id) {
        return performanceMapper.selectPerformanceById(id);
    }
}