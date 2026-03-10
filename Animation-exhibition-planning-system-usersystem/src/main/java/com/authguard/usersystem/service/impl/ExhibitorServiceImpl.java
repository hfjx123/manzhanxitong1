package com.authguard.usersystem.service.impl;

import com.authguard.usersystem.entity.Exhibitor;
import com.authguard.usersystem.mapper.ExhibitorMapper;
import com.authguard.usersystem.service.ExhibitorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExhibitorServiceImpl implements ExhibitorService {

    @Autowired
    private ExhibitorMapper exhibitorMapper;

    @Override
    public List<Exhibitor> findByUId(String uId) {
        return exhibitorMapper.findByUId(uId);
    }

    @Override
    public Exhibitor findById(Long exhibitorId) {
        return exhibitorMapper.findById(exhibitorId);
    }

    @Override
    public int createExhibitor(Exhibitor exhibitor) {
        return exhibitorMapper.insert(exhibitor);
    }

    @Override
    public int updateExhibitor(Exhibitor exhibitor) {
        return exhibitorMapper.update(exhibitor);
    }
}