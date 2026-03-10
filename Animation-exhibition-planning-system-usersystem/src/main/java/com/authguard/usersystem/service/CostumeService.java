package com.authguard.usersystem.service;

import com.authguard.usersystem.entity.Costume;

import java.util.List;

public interface CostumeService {
    List<Costume> getAvailableCostumes();
}