package com.example.ai_mock_interview_backend.service;

import com.example.ai_mock_interview_backend.entity.EvaluationResult;
import com.example.ai_mock_interview_backend.entity.InterviewResult;
import com.example.ai_mock_interview_backend.entity.InterviewSession;
import com.example.ai_mock_interview_backend.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InterviewResultService {

    @Autowired
    private InterviewResultRepository interviewResultRepository;

    @Autowired
    private InterviewSessionRepository interviewSessionRepository;

    @Autowired
    private InterviewQuestionRepository interviewQuestionRepository;

    @Autowired
    private InterviewAnswerRepository interviewAnswerRepository;

    @Autowired
    private EvaluationResultRepository evaluationResultRepository;

    @Transactional
    public InterviewResult completeInterview(Long sessionId) {

        // 1. Validate interview session
        InterviewSession session = interviewSessionRepository
                .findById(sessionId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Interview session not found"));

        // 2. Return existing result if already generated
        InterviewResult existingResult = interviewResultRepository
                .findByInterviewSession_SessionId(sessionId)
                .orElse(null);

        if (existingResult != null) {
            return existingResult;
        }

        // 3. Check interview status
        if (!"IN_PROGRESS".equals(session.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Interview session is not active");
        }

        // 4. Count questions and answers
        int totalQuestions = Math.toIntExact(
                interviewQuestionRepository
                        .countByInterviewSession_SessionId(sessionId));

        int answeredQuestions = Math.toIntExact(
                interviewAnswerRepository
                        .countByInterviewSession_SessionId(sessionId));

        // 5. Retrieve evaluation results
        List<EvaluationResult> evaluations =
                evaluationResultRepository
                        .findByInterviewAnswer_InterviewSession_SessionId(
                                sessionId);

        int evaluatedQuestions = evaluations.size();

        // 6. Validate evaluation results
        if (evaluatedQuestions == 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "No evaluated answers found");
        }

        if (answeredQuestions != evaluatedQuestions) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "All submitted answers must be evaluated");
        }

        // 7. Initialize score variables
        double totalCorrectness = 0;
        double totalRelevance = 0;
        double totalCompleteness = 0;
        double totalClarity = 0;
        double totalScore = 0;

        // 8. Calculate total scores
        for (EvaluationResult evaluation : evaluations) {

            totalCorrectness += evaluation.getCorrectness();
            totalRelevance += evaluation.getRelevance();
            totalCompleteness += evaluation.getCompleteness();
            totalClarity += evaluation.getClarity();
            totalScore += evaluation.getScore();
        }

        // 9. Calculate average metrics
        double averageCorrectness =
                totalCorrectness / evaluatedQuestions;

        double averageRelevance =
                totalRelevance / evaluatedQuestions;

        double averageCompleteness =
                totalCompleteness / evaluatedQuestions;

        double averageClarity =
                totalClarity / evaluatedQuestions;

        // Convert score from 0-10 to 0-100
        double finalScore =
                (totalScore / evaluatedQuestions) * 10;

        // 10. Create final interview result
        InterviewResult result = new InterviewResult();

        result.setInterviewSession(session);
        result.setTotalQuestions(totalQuestions);
        result.setAnsweredQuestions(answeredQuestions);
        result.setEvaluatedQuestions(evaluatedQuestions);

        result.setAverageCorrectness(roundScore(averageCorrectness));
        result.setAverageRelevance(roundScore(averageRelevance));
        result.setAverageCompleteness(roundScore(averageCompleteness));
        result.setAverageClarity(roundScore(averageClarity));

        result.setFinalScore(roundScore(finalScore));

        // 11. Save final result
        InterviewResult savedResult =
                interviewResultRepository.save(result);

        // 12. Update interview session
        session.setStatus("COMPLETED");
        session.setEndedAt(LocalDateTime.now());

        interviewSessionRepository.save(session);

        return savedResult;
    }

    // Retrieve final interview result
    public InterviewResult getResultBySessionId(Long sessionId) {

        return interviewResultRepository
                .findByInterviewSession_SessionId(sessionId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Interview result not found"));
    }

    // Round score to two decimal places
    private double roundScore(double score) {
        return Math.round(score * 100.0) / 100.0;
    }
}
