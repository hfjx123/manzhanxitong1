package com.authguard.usersystem.service.impl;

import com.authguard.usersystem.entity.Merchandise;
import com.authguard.usersystem.mapper.MerchandiseMapper;
import com.authguard.usersystem.service.MerchandiseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MerchandiseServiceImpl implements MerchandiseService {

    @Autowired
    private MerchandiseMapper merchandiseMapper;

    @Override
    public List<Merchandise> getAvailableMerchandise() {
        return merchandiseMapper.selectAvailableMerchandise();
    }
}