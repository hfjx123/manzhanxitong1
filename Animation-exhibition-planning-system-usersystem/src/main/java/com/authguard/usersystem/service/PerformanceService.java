package com.authguard.usersystem.service;

import com.authguard.usersystem.entity.Performance;

import java.util.List;

public interface PerformanceService {
    List<Performance> getAvailablePerformances();
    Performance getPerformanceById(Long id);
}