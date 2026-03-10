package com.authguard.usersystem.mapper;

import com.authguard.usersystem.entity.Lottery;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface LotteryMapper {
    List<Lottery> selectAvailableLotteries();
}