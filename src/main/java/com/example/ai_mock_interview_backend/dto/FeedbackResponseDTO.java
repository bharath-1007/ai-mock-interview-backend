package com.example.ai_mock_interview_backend.dto;

import java.util.List;

public record FeedbackResponseDTO(

        String overallFeedback,

        List<String> strengths,

        List<String> weaknesses,

        List<String> improvementSuggestions,

        List<String> recommendedTopics,

        String readinessLevel

) {
}

