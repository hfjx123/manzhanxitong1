package com.authguard.usersystem.service.impl;

import com.authguard.usersystem.entity.Costume;
import com.authguard.usersystem.mapper.CostumeMapper;
import com.authguard.usersystem.service.CostumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CostumeServiceImpl implements CostumeService {

    @Autowired
    private CostumeMapper costumeMapper;

    @Override
    public List<Costume> getAvailableCostumes() {
        return costumeMapper.selectAvailableCostumes();
    }
}