package com.authguard.usersystem.service.impl;

import com.authguard.usersystem.entity.Announcement;
import com.authguard.usersystem.mapper.AnnouncementMapper;
import com.authguard.usersystem.service.AnnouncementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnnouncementServiceImpl implements AnnouncementService {

    @Autowired
    private AnnouncementMapper announcementMapper;

    @Override
    public List<Announcement> getActiveAnnouncements() {
        return announcementMapper.selectActiveAnnouncements();
    }

    @Override
    public Announcement getAnnouncementById(Long id) {
        return announcementMapper.selectAnnouncementById(id);
    }
}