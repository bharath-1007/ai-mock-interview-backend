package com.example.ai_mock_interview_backend.repository;

import com.example.ai_mock_interview_backend.entity.EvaluationResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EvaluationResultRepository
        extends JpaRepository<EvaluationResult, Long> {

    EvaluationResult findByInterviewAnswer_AnswerId(
            Long answerId);

    List<EvaluationResult>
    findByInterviewAnswer_InterviewSession_SessionId(
            Long sessionId);

    boolean existsByInterviewAnswer_AnswerId(
            Long answerId);
}
