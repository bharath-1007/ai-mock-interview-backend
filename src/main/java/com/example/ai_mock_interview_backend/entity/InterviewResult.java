package com.example.ai_mock_interview_backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "interview_results")
public class InterviewResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long resultId;

    @OneToOne
    @JoinColumn(name = "session_id", nullable = false, unique = true)
    private InterviewSession interviewSession;

    @Column(nullable = false)
    private Integer totalQuestions;

    @Column(nullable = false)
    private Integer answeredQuestions;

    @Column(nullable = false)
    private Integer evaluatedQuestions;

    @Column(nullable = false)
    private Double averageCorrectness;

    @Column(nullable = false)
    private Double averageRelevance;

    @Column(nullable = false)
    private Double averageCompleteness;

    @Column(nullable = false)
    private Double averageClarity;

    @Column(nullable = false)
    private Double finalScore;

    private LocalDateTime createdAt;

    public InterviewResult() {
    }

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public Long getResultId() {
        return resultId;
    }

    public void setResultId(Long resultId) {
        this.resultId = resultId;
    }

    public InterviewSession getInterviewSession() {
        return interviewSession;
    }

    public void setInterviewSession(InterviewSession interviewSession) {
        this.interviewSession = interviewSession;
    }

    public Integer getTotalQuestions() {
        return totalQuestions;
    }

    public void setTotalQuestions(Integer totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    public Integer getAnsweredQuestions() {
        return answeredQuestions;
    }

    public void setAnsweredQuestions(Integer answeredQuestions) {
        this.answeredQuestions = answeredQuestions;
    }

    public Integer getEvaluatedQuestions() {
        return evaluatedQuestions;
    }

    public void setEvaluatedQuestions(Integer evaluatedQuestions) {
        this.evaluatedQuestions = evaluatedQuestions;
    }

    public Double getAverageCorrectness() {
        return averageCorrectness;
    }

    public void setAverageCorrectness(Double averageCorrectness) {
        this.averageCorrectness = averageCorrectness;
    }

    public Double getAverageRelevance() {
        return averageRelevance;
    }

    public void setAverageRelevance(Double averageRelevance) {
        this.averageRelevance = averageRelevance;
    }

    public Double getAverageCompleteness() {
        return averageCompleteness;
    }

    public void setAverageCompleteness(Double averageCompleteness) {
        this.averageCompleteness = averageCompleteness;
    }

    public Double getAverageClarity() {
        return averageClarity;
    }

    public void setAverageClarity(Double averageClarity) {
        this.averageClarity = averageClarity;
    }

    public Double getFinalScore() {
        return finalScore;
    }

    public void setFinalScore(Double finalScore) {
        this.finalScore = finalScore;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
