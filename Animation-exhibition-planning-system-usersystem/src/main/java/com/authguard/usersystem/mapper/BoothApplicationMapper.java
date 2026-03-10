package com.authguard.usersystem.mapper;

import com.authguard.usersystem.entity.BoothApplication;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BoothApplicationMapper {
    List<BoothApplication> findByExhibitorId(Long exhibitorId);
    int insert(BoothApplication boothApplication);
    int update(BoothApplication boothApplication);
}