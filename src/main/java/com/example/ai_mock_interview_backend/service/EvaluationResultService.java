package com.example.ai_mock_interview_backend.service;

import com.example.ai_mock_interview_backend.entity.*;
import com.example.ai_mock_interview_backend.repository.*;
import com.example.ai_mock_interview_backend.dto.*;
import com.example.ai_mock_interview_backend.client.AIServiceClient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EvaluationResultService {

    @Autowired
    private EvaluationResultRepository evaluationResultRepository;

    @Autowired
    private InterviewAnswerRepository interviewAnswerRepository;

    @Autowired
    private AIServiceClient aiServiceClient;

    @Autowired
    private AdaptiveDifficultyService adaptiveDifficultyService;


    // Evaluate candidate answer
    @Transactional
    public EvaluationResult evaluateAnswer(Long answerId) {

        InterviewAnswer answer = interviewAnswerRepository
                .findById(answerId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Interview answer not found"
                ));

        // Check existing evaluation
        EvaluationResult existingResult =
                evaluationResultRepository
                        .findByInterviewAnswer_AnswerId(answerId);

        if (existingResult != null) {
            return existingResult;
        }

        InterviewQuestion question =
                answer.getInterviewQuestion();

        InterviewSession session =
                answer.getInterviewSession();

        // Check whether interview is active
        if (!"IN_PROGRESS".equals(session.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Interview session is not active"
            );
        }

        // Prepare request for Python AI service
        EvaluationRequestDTO request =
                new EvaluationRequestDTO(
                        question.getQuestionText(),
                        answer.getAnswerText(),
                        session.getInterviewType(),
                        question.getDifficulty(),
                        session.getTopic()
                );

        // Call Python AI service
        EvaluationResponseDTO response =
                aiServiceClient.evaluateAnswer(request);

        if (response == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "Empty response from AI service"
            );
        }

        // Create evaluation result
        EvaluationResult result = new EvaluationResult();

        result.setInterviewAnswer(answer);
        result.setCorrectness(response.correctness());
        result.setRelevance(response.relevance());
        result.setCompleteness(response.completeness());
        result.setClarity(response.clarity());
        result.setScore(response.score());
        result.setFeedback(response.feedback());

        result.setImprovementSuggestion(
                response.improvementSuggestion()
        );

        // Store result in MySQL
        EvaluationResult savedResult =
                evaluationResultRepository.save(result);

        // Adaptive difficulty update
        adaptiveDifficultyService.updateDifficulty(
                session.getSessionId(),
                savedResult.getScore()
        );

        return savedResult;
    }


    // Get evaluation by answer ID
    public EvaluationResult getEvaluationByAnswerId(
            Long answerId) {

        EvaluationResult result =
                evaluationResultRepository
                        .findByInterviewAnswer_AnswerId(answerId);

        if (result == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Evaluation result not found"
            );
        }

        return result;
    }


    // Get all evaluations for an interview session
    public List<EvaluationResult> getEvaluationsBySessionId(
            Long sessionId) {

        return evaluationResultRepository
                .findByInterviewAnswer_InterviewSession_SessionId(
                        sessionId
                );
    }
}