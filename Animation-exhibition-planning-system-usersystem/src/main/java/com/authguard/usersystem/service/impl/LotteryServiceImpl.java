package com.authguard.usersystem.service.impl;

import com.authguard.usersystem.entity.Lottery;
import com.authguard.usersystem.mapper.LotteryMapper;
import com.authguard.usersystem.service.LotteryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LotteryServiceImpl implements LotteryService {

    @Autowired
    private LotteryMapper lotteryMapper;

    @Override
    public List<Lottery> getAvailableLotteries() {
        return lotteryMapper.selectAvailableLotteries();
    }
}