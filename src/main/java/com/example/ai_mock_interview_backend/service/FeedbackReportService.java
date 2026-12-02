package com.example.ai_mock_interview_backend.service;

import com.example.ai_mock_interview_backend.client.AIServiceClient;
import com.example.ai_mock_interview_backend.dto.*;
import com.example.ai_mock_interview_backend.entity.*;
import com.example.ai_mock_interview_backend.repository.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.client.RestClientException;
import tools.jackson.core.JacksonException;

import java.util.ArrayList;
import java.util.List;

@Service
public class FeedbackReportService {

    @Autowired
    private FeedbackReportRepository feedbackReportRepository;

    @Autowired
    private InterviewResultRepository interviewResultRepository;

    @Autowired
    private EvaluationResultRepository evaluationResultRepository;

    @Autowired
    private AIServiceClient aiServiceClient;

    @Autowired
    private ObjectMapper objectMapper;

    public FeedbackReport generateFeedback(Long sessionId) {

        // 1. Retrieve final interview result
        InterviewResult result = interviewResultRepository
                .findByInterviewSession_SessionId(sessionId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Interview result not found"));

        InterviewSession session = result.getInterviewSession();

        // 2. Validate interview status
        if (!"COMPLETED".equals(
                String.valueOf(session.getStatus()))) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Interview is not completed");
        }

        // 3. Check whether feedback already exists
        FeedbackReport existingReport =
                feedbackReportRepository
                        .findByInterviewResult_ResultId(
                                result.getResultId())
                        .orElse(null);

        if (existingReport != null) {
            return existingReport;
        }

        // 4. Retrieve all evaluation results
        List<EvaluationResult> evaluations =
                evaluationResultRepository
                        .findByInterviewAnswer_InterviewSession_SessionId(
                                sessionId);

        if (evaluations.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "No evaluation results found");
        }

        // 5. Prepare individual question evaluations
        List<QuestionEvaluationDTO> questionEvaluations =
                new ArrayList<>();

        for (EvaluationResult evaluation : evaluations) {

            InterviewAnswer answer =
                    evaluation.getInterviewAnswer();

            InterviewQuestion question =
                    answer.getInterviewQuestion();

            QuestionEvaluationDTO questionDTO =
                    new QuestionEvaluationDTO(

                            question.getQuestionText(),
                            answer.getAnswerText(),
                            String.valueOf(question.getDifficulty()),

                            evaluation.getCorrectness(),
                            evaluation.getRelevance(),
                            evaluation.getCompleteness(),
                            evaluation.getClarity(),
                            evaluation.getScore()
                    );

            questionEvaluations.add(questionDTO);
        }

        // 6. Construct feedback request
        FeedbackRequestDTO request = new FeedbackRequestDTO(

                String.valueOf(session.getInterviewType()),
                session.getTopic(),

                result.getTotalQuestions(),
                result.getAnsweredQuestions(),
                result.getEvaluatedQuestions(),

                result.getAverageCorrectness(),
                result.getAverageRelevance(),
                result.getAverageCompleteness(),
                result.getAverageClarity(),

                result.getFinalScore(),

                questionEvaluations
        );

        // 7. Call Python AI service
        FeedbackResponseDTO response;

        try {
            response = aiServiceClient.generateFeedback(request);

        } catch (RestClientException e) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "AI feedback service is unavailable", e);
        }

        // 8. Validate AI response
        if (response == null ||
                response.overallFeedback() == null ||
                response.overallFeedback().isBlank() ||
                response.strengths() == null ||
                response.weaknesses() == null ||
                response.improvementSuggestions() == null ||
                response.recommendedTopics() == null ||
                response.readinessLevel() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "Invalid feedback response from AI service");
        }

        // 9. Create feedback report
        FeedbackReport feedbackReport = new FeedbackReport();

        feedbackReport.setInterviewResult(result);

        feedbackReport.setOverallFeedback(
                response.overallFeedback());

        feedbackReport.setStrengths(
                convertToJson(response.strengths()));

        feedbackReport.setWeaknesses(
                convertToJson(response.weaknesses()));

        feedbackReport.setImprovementSuggestions(
                convertToJson(response.improvementSuggestions()));

        feedbackReport.setRecommendedTopics(
                convertToJson(response.recommendedTopics()));

        feedbackReport.setReadinessLevel(
                response.readinessLevel());

        // 10. Save feedback report
        return feedbackReportRepository.save(feedbackReport);
    }

    // Retrieve feedback using session ID
    public FeedbackReport getFeedbackBySessionId(Long sessionId) {

        return feedbackReportRepository
                .findByInterviewResult_InterviewSession_SessionId(
                        sessionId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Feedback report not found"));
    }

    // Convert List<String> into JSON String
    private String convertToJson(List<String> values) {

        try {
            return objectMapper.writeValueAsString(values);

        } catch (JacksonException e) {

            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Failed to serialize feedback data", e);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
