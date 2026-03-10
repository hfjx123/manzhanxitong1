package com.authguard.usersystem.controller;

import com.authguard.usersystem.entity.Booth;
import com.authguard.usersystem.service.BoothService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/booths")
public class BoothController {

    @Autowired
    private BoothService boothService;

    // 查询所有展位
    @GetMapping
    public List<Booth> getAllBooths() {
        return boothService.findAll();
    }
}