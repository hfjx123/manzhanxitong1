package com.authguard.usersystem.service.impl;

import com.authguard.usersystem.entity.FoodStall;
import com.authguard.usersystem.mapper.FoodStallMapper;
import com.authguard.usersystem.service.FoodStallService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodStallServiceImpl implements FoodStallService {

    @Autowired
    private FoodStallMapper foodStallMapper;

    @Override
    public List<FoodStall> getAvailableFoodStalls() {
        return foodStallMapper.selectAvailableFoodStalls();
    }
}