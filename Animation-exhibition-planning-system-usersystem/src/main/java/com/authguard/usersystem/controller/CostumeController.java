package com.authguard.usersystem.controller;

import com.authguard.usersystem.entity.Costume;
import com.authguard.usersystem.service.CostumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/costumes")
public class CostumeController {

    @Autowired
    private CostumeService costumeService;

    @GetMapping("/available")
    public ResponseEntity<List<Costume>> getAvailableCostumes() {
        List<Costume> costumes = costumeService.getAvailableCostumes();
        return ResponseEntity.ok(costumes);
    }
}