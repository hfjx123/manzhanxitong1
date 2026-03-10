package com.authguard.usersystem.controller;

import com.authguard.usersystem.entity.Performance;
import com.authguard.usersystem.service.PerformanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/performances")
public class PerformanceController {

    @Autowired
    private PerformanceService performanceService;

    @GetMapping("/available")
    public ResponseEntity<List<Performance>> getAvailablePerformances() {
        List<Performance> performances = performanceService.getAvailablePerformances();
        return ResponseEntity.ok(performances);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Performance> getPerformanceById(@PathVariable Long id) {
        Performance performance = performanceService.getPerformanceById(id);
        return performance != null ? ResponseEntity.ok(performance) : ResponseEntity.notFound().build();
    }
}