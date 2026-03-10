package com.authguard.usersystem.controller;

import com.authguard.usersystem.entity.Merchandise;
import com.authguard.usersystem.service.MerchandiseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/merchandise")
public class MerchandiseController {

    @Autowired
    private MerchandiseService merchandiseService;

    @GetMapping("/available")
    public ResponseEntity<List<Merchandise>> getAvailableMerchandise() {
        List<Merchandise> merchandise = merchandiseService.getAvailableMerchandise();
        return ResponseEntity.ok(merchandise);
    }
}