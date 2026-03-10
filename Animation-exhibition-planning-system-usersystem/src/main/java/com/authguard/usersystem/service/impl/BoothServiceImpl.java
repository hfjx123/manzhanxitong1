package com.authguard.usersystem.service.impl;

import com.authguard.usersystem.entity.Booth;
import com.authguard.usersystem.mapper.BoothMapper;
import com.authguard.usersystem.service.BoothService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BoothServiceImpl implements BoothService {

    @Autowired
    private BoothMapper boothMapper;

    @Override
    public List<Booth> findAll() {
        return boothMapper.findAll();
    }
}