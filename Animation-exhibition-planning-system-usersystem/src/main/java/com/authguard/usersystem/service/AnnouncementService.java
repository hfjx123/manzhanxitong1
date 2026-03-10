package com.authguard.usersystem.service;

import com.authguard.usersystem.entity.Announcement;

import java.util.List;

public interface AnnouncementService {
    List<Announcement> getActiveAnnouncements();
    Announcement getAnnouncementById(Long id);
}