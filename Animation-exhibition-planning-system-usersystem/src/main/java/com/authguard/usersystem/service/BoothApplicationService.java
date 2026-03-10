package com.authguard.usersystem.service;

import com.authguard.usersystem.entity.BoothApplication;

import java.util.List;

public interface BoothApplicationService {
    List<BoothApplication> findByExhibitorId(Long exhibitorId);
    int createBoothApplication(BoothApplication boothApplication);
    int updateBoothApplication(BoothApplication boothApplication);
}