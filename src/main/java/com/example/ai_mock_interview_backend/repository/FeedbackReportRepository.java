package com.example.ai_mock_interview_backend.repository;

import com.example.ai_mock_interview_backend.entity.FeedbackReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FeedbackReportRepository
        extends JpaRepository<FeedbackReport, Long> {

    Optional<FeedbackReport> findByInterviewResult_ResultId(
            Long resultId);

    Optional<FeedbackReport>
    findByInterviewResult_InterviewSession_SessionId(
            Long sessionId);

    boolean existsByInterviewResult_ResultId(Long resultId);
}
