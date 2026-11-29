package com.example.ai_mock_interview_backend.controller;

import com.example.ai_mock_interview_backend.entity.EvaluationResult;
import com.example.ai_mock_interview_backend.service.EvaluationResultService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/evaluations")
public class EvaluationResultController {

    @Autowired
    private EvaluationResultService evaluationResultService;

    // Evaluate candidate answer
    @PostMapping("/evaluate/{answerId}")
    public ResponseEntity<EvaluationResult> evaluateAnswer(
            @PathVariable Long answerId) {

        return ResponseEntity.ok(
                evaluationResultService.evaluateAnswer(answerId)
        );
    }

    // Get evaluation by answer ID
    @GetMapping("/answer/{answerId}")
    public ResponseEntity<EvaluationResult> getEvaluationByAnswerId(
            @PathVariable Long answerId) {

        return ResponseEntity.ok(
                evaluationResultService.getEvaluationByAnswerId(answerId)
        );
    }

    // Get all evaluations by session ID
    @GetMapping("/session/{sessionId}")
    public ResponseEntity<List<EvaluationResult>> getEvaluationsBySessionId(
            @PathVariable Long sessionId) {

        return ResponseEntity.ok(
                evaluationResultService.getEvaluationsBySessionId(sessionId)
        );
    }
}
