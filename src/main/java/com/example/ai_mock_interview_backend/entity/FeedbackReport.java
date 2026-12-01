package com.example.ai_mock_interview_backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "feedback_reports")
public class FeedbackReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long feedbackId;

    @OneToOne
    @JoinColumn(name = "result_id", nullable = false, unique = true)
    private InterviewResult interviewResult;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String overallFeedback;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String strengths;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String weaknesses;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String improvementSuggestions;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String recommendedTopics;

    @Column(nullable = false)
    private String readinessLevel;

    private LocalDateTime createdAt;

    public FeedbackReport() {
    }

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public Long getFeedbackId() {
        return feedbackId;
    }

    public void setFeedbackId(Long feedbackId) {
        this.feedbackId = feedbackId;
    }

    public InterviewResult getInterviewResult() {
        return interviewResult;
    }

    public void setInterviewResult(InterviewResult interviewResult) {
        this.interviewResult = interviewResult;
    }

    public String getOverallFeedback() {
        return overallFeedback;
    }

    public void setOverallFeedback(String overallFeedback) {
        this.overallFeedback = overallFeedback;
    }

    public String getStrengths() {
        return strengths;
    }

    public void setStrengths(String strengths) {
        this.strengths = strengths;
    }

    public String getWeaknesses() {
        return weaknesses;
    }

    public void setWeaknesses(String weaknesses) {
        this.weaknesses = weaknesses;
    }

    public String getImprovementSuggestions() {
        return improvementSuggestions;
    }

    public void setImprovementSuggestions(String improvementSuggestions) {
        this.improvementSuggestions = improvementSuggestions;
    }

    public String getRecommendedTopics() {
        return recommendedTopics;
    }

    public void setRecommendedTopics(String recommendedTopics) {
        this.recommendedTopics = recommendedTopics;
    }

    public String getReadinessLevel() {
        return readinessLevel;
    }

    public void setReadinessLevel(String readinessLevel) {
        this.readinessLevel = readinessLevel;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
