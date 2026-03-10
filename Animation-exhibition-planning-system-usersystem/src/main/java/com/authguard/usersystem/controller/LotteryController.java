package com.authguard.usersystem.controller;

import com.authguard.usersystem.entity.Lottery;
import com.authguard.usersystem.service.LotteryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/lotteries")
public class LotteryController {

    @Autowired
    private LotteryService lotteryService;

    @GetMapping("/available")
    public ResponseEntity<List<Lottery>> getAvailableLotteries() {
        List<Lottery> lotteries = lotteryService.getAvailableLotteries();
        return ResponseEntity.ok(lotteries);
    }
}