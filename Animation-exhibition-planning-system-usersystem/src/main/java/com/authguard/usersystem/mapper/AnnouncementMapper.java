package com.authguard.usersystem.mapper;

import com.authguard.usersystem.entity.Announcement;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AnnouncementMapper {
    List<Announcement> selectActiveAnnouncements();
    Announcement selectAnnouncementById(Long id);
}