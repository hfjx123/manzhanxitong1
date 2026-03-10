package com.authguard.usersystem.service;

import com.authguard.usersystem.entity.Lottery;

import java.util.List;

public interface LotteryService {
    List<Lottery> getAvailableLotteries();
}