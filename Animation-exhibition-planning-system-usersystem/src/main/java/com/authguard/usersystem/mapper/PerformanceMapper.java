package com.authguard.usersystem.mapper;

import com.authguard.usersystem.entity.Performance;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PerformanceMapper {
    List<Performance> selectAvailablePerformances();
    Performance selectPerformanceById(@Param("id") Long id);
}