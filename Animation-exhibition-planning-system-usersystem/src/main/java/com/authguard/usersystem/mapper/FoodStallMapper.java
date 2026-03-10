package com.authguard.usersystem.mapper;

import com.authguard.usersystem.entity.FoodStall;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FoodStallMapper {
    List<FoodStall> selectAvailableFoodStalls();
}