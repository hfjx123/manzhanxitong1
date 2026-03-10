package com.authguard.usersystem.controller;

import com.authguard.usersystem.entity.SurveyResponse;
import com.authguard.usersystem.service.SurveyResponseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/survey-responses")
public class SurveyResponseController {

    @Autowired
    private SurveyResponseService surveyResponseService;

    @PostMapping
    public ResponseEntity<SurveyResponse> createSurveyResponse(@RequestBody SurveyResponse surveyResponse) {
        SurveyResponse created = surveyResponseService.createSurveyResponse(surveyResponse);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/user/{uId}")
    public ResponseEntity<List<SurveyResponse>> getResponsesByUserId(@PathVariable String uId) {
        List<SurveyResponse> responses = surveyResponseService.findByUserId(uId);
        return ResponseEntity.ok(responses);
    }
}