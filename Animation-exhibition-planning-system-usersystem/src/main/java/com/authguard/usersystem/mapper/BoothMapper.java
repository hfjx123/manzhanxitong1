package com.authguard.usersystem.mapper;

import com.authguard.usersystem.entity.Booth;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BoothMapper {
    List<Booth> findAll();
}