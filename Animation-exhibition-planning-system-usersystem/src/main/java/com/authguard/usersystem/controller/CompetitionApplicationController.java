package com.authguard.usersystem.controller;

import com.authguard.usersystem.entity.CompetitionApplication;
import com.authguard.usersystem.service.CompetitionApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/competition-applications")
public class CompetitionApplicationController {

    @Autowired
    private CompetitionApplicationService applicationService;

    @PostMapping
    public ResponseEntity<CompetitionApplication> createCompetitionApplication(@RequestBody CompetitionApplication application) {
        CompetitionApplication created = applicationService.createCompetitionApplication(application);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/user/{uId}")
    public ResponseEntity<List<CompetitionApplication>> getApplicationsByUserId(@PathVariable Long uId) {
        List<CompetitionApplication> applications = applicationService.getApplicationsByUserId(uId);
        return ResponseEntity.ok(applications);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompetitionApplication> updateCompetitionApplication(
            @PathVariable Long id, @RequestBody CompetitionApplication application) {
        CompetitionApplication updated = applicationService.updateCompetitionApplication(id, application);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }
}