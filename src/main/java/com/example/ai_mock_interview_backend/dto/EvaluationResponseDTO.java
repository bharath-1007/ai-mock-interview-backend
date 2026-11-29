package com.example.ai_mock_interview_backend.dto;

public record EvaluationResponseDTO(
        double correctness,
        double relevance,
        double completeness,
        double clarity,
        double score,
        String feedback,
        String improvementSuggestion
) {
}
