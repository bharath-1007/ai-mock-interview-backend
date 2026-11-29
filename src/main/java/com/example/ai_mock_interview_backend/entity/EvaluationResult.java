package com.example.ai_mock_interview_backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "evaluation_results")
public class EvaluationResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long evaluationId;

    @OneToOne
    @JoinColumn(
            name = "answer_id",
            nullable = false,
            unique = true
    )
    private InterviewAnswer interviewAnswer;

    @Column(nullable = false)
    private double correctness;

    @Column(nullable = false)
    private double relevance;

    @Column(nullable = false)
    private double completeness;

    @Column(nullable = false)
    private double clarity;

    @Column(nullable = false)
    private double score;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String feedback;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String improvementSuggestion;

    @Column(nullable = false)
    private LocalDateTime evaluatedAt;

    public EvaluationResult() {
    }

    @PrePersist
    public void onCreate() {
        evaluatedAt = LocalDateTime.now();
    }

    public Long getEvaluationId() {
        return evaluationId;
    }

    public void setEvaluationId(Long evaluationId) {
        this.evaluationId = evaluationId;
    }

    public InterviewAnswer getInterviewAnswer() {
        return interviewAnswer;
    }

    public void setInterviewAnswer(
            InterviewAnswer interviewAnswer) {
        this.interviewAnswer = interviewAnswer;
    }

    public double getCorrectness() {
        return correctness;
    }

    public void setCorrectness(double correctness) {
        this.correctness = correctness;
    }

    public double getRelevance() {
        return relevance;
    }

    public void setRelevance(double relevance) {
        this.relevance = relevance;
    }

    public double getCompleteness() {
        return completeness;
    }

    public void setCompleteness(double completeness) {
        this.completeness = completeness;
    }

    public double getClarity() {
        return clarity;
    }

    public void setClarity(double clarity) {
        this.clarity = clarity;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public String getImprovementSuggestion() {
        return improvementSuggestion;
    }

    public void setImprovementSuggestion(
            String improvementSuggestion) {
        this.improvementSuggestion =
                improvementSuggestion;
    }

    public LocalDateTime getEvaluatedAt() {
        return evaluatedAt;
    }

    public void setEvaluatedAt(
            LocalDateTime evaluatedAt) {
        this.evaluatedAt = evaluatedAt;
    }
}
