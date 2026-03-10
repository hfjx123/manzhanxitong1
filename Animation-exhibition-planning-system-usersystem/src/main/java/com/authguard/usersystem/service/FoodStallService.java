package com.authguard.usersystem.service;

import com.authguard.usersystem.entity.FoodStall;

import java.util.List;

public interface FoodStallService {
    List<FoodStall> getAvailableFoodStalls();
}