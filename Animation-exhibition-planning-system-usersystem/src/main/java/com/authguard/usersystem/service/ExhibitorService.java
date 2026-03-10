package com.authguard.usersystem.service;

import com.authguard.usersystem.entity.Exhibitor;

import java.util.List;

public interface ExhibitorService {
    List<Exhibitor> findByUId(String uId);
    Exhibitor findById(Long exhibitorId);
    int createExhibitor(Exhibitor exhibitor);
    int updateExhibitor(Exhibitor exhibitor);
}