package com.example.ai_mock_interview_backend.controller;

import com.example.ai_mock_interview_backend.entity.FeedbackReport;
import com.example.ai_mock_interview_backend.service.FeedbackReportService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackReportController {

    @Autowired
    private FeedbackReportService feedbackReportService;

    // Generate AI feedback report
    @PostMapping("/generate/{sessionId}")
    public ResponseEntity<FeedbackReport> generateFeedback(
            @PathVariable Long sessionId) {

        FeedbackReport feedback =
                feedbackReportService.generateFeedback(sessionId);

        return ResponseEntity.ok(feedback);
    }

    // Retrieve existing feedback report
    @GetMapping("/session/{sessionId}")
    public ResponseEntity<FeedbackReport> getFeedbackBySessionId(
            @PathVariable Long sessionId) {

        FeedbackReport feedback =
                feedbackReportService.getFeedbackBySessionId(sessionId);

        return ResponseEntity.ok(feedback);
    }
}
