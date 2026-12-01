package com.example.ai_mock_interview_backend.dto;

import java.util.List;

public record FeedbackRequestDTO(

        String interviewType,
        String topic,

        Integer totalQuestions,
        Integer answeredQuestions,
        Integer evaluatedQuestions,

        Double averageCorrectness,
        Double averageRelevance,
        Double averageCompleteness,
        Double averageClarity,

        Double finalScore,

        List<QuestionEvaluationDTO> evaluations

) {}
