package com.authguard.usersystem.mapper;

import com.authguard.usersystem.entity.Costume;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CostumeMapper {
    List<Costume> selectAvailableCostumes();
}