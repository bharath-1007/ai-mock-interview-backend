package com.example.ai_mock_interview_backend.controller;

import com.example.ai_mock_interview_backend.entity.InterviewResult;
import com.example.ai_mock_interview_backend.service.InterviewResultService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/results")
public class InterviewResultController {

    @Autowired
    private InterviewResultService interviewResultService;

    // Complete interview and calculate final score
    @PostMapping("/complete/{sessionId}")
    public ResponseEntity<InterviewResult> completeInterview(
            @PathVariable Long sessionId) {

        InterviewResult result =
                interviewResultService.completeInterview(sessionId);

        return ResponseEntity.ok(result);
    }

    // Get final result using session ID
    @GetMapping("/session/{sessionId}")
    public ResponseEntity<InterviewResult> getResultBySessionId(
            @PathVariable Long sessionId) {

        InterviewResult result =
                interviewResultService.getResultBySessionId(sessionId);

        return ResponseEntity.ok(result);
    }
}
