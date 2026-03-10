package com.authguard.usersystem.controller;

import com.authguard.usersystem.entity.FoodStall;
import com.authguard.usersystem.service.FoodStallService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/food-stalls")
public class FoodStallController {

    @Autowired
    private FoodStallService foodStallService;

    @GetMapping("/available")
    public ResponseEntity<List<FoodStall>> getAvailableFoodStalls() {
        List<FoodStall> foodStalls = foodStallService.getAvailableFoodStalls();
        return ResponseEntity.ok(foodStalls);
    }
}