package com.example.ai_mock_interview_backend.dto;

public record QuestionEvaluationDTO(

        String question,
        String answer,
        String difficulty,

        Double correctness,
        Double relevance,
        Double completeness,
        Double clarity,
        Double score

) {
}
