package com.example.ai_mock_interview_backend.repository;

import com.example.ai_mock_interview_backend.entity.InterviewResult;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface InterviewResultRepository
        extends JpaRepository<InterviewResult, Long> {

    Optional<InterviewResult> findByInterviewSession_SessionId(
            Long sessionId);

    boolean existsByInterviewSession_SessionId(Long sessionId);
}