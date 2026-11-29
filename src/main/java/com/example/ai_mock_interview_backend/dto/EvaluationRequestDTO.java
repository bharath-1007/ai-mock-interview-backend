package com.example.ai_mock_interview_backend.dto;

public record EvaluationRequestDTO(
        String question,
        String answer,
        String interviewType,
        String difficulty,
        String topic
) {
}
