package com.authguard.usersystem.service.impl;

import com.authguard.usersystem.entity.BoothApplication;
import com.authguard.usersystem.mapper.BoothApplicationMapper;
import com.authguard.usersystem.service.BoothApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BoothApplicationServiceImpl implements BoothApplicationService {

    @Autowired
    private BoothApplicationMapper boothApplicationMapper;

    @Override
    public List<BoothApplication> findByExhibitorId(Long exhibitorId) {
        return boothApplicationMapper.findByExhibitorId(exhibitorId);
    }

    @Override
    public int createBoothApplication(BoothApplication boothApplication) {
        return boothApplicationMapper.insert(boothApplication);
    }

    @Override
    public int updateBoothApplication(BoothApplication boothApplication) {
        return boothApplicationMapper.update(boothApplication);
    }
}