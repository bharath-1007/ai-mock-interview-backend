package com.example.ai_mock_interview_backend.service;

import com.example.ai_mock_interview_backend.entity.InterviewSession;
import com.example.ai_mock_interview_backend.repository.InterviewSessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdaptiveDifficultyService {

    @Autowired
    private InterviewSessionRepository interviewSessionRepository;

    public String determineDifficulty(
            String currentDifficulty, double score) {

        // Validate score between 0 and 10
        if (!Double.isFinite(score) || score < 0 || score > 10) {
            throw new IllegalArgumentException(
                    "Invalid evaluation score"
            );
        }

        // Validate current difficulty
        if (!"EASY".equals(currentDifficulty)
                && !"MEDIUM".equals(currentDifficulty)
                && !"HARD".equals(currentDifficulty)) {

            throw new IllegalArgumentException(
                    "Invalid difficulty"
            );
        }

        // Increase difficulty
        if (score >= 8) {

            switch (currentDifficulty) {

                case "EASY":
                    return "MEDIUM";

                case "MEDIUM":
                    return "HARD";

                case "HARD":
                    return "HARD";
            }
        }

        // Decrease difficulty
        else if (score < 4) {

            switch (currentDifficulty) {

                case "HARD":
                    return "MEDIUM";

                case "MEDIUM":
                    return "EASY";

                case "EASY":
                    return "EASY";
            }
        }

        // Maintain current difficulty
        return currentDifficulty;
    }


    @Transactional
    public String updateDifficulty(Long sessionId, double score) {

        InterviewSession session = interviewSessionRepository
                .findById(sessionId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Interview session not found"
                        ));

        // Check interview status
        if (!"IN_PROGRESS".equals(session.getStatus())) {

            throw new IllegalStateException(
                    "Interview is not active"
            );
        }

        String currentDifficulty = session.getDifficulty();

        String nextDifficulty =
                determineDifficulty(currentDifficulty, score);

        // Update session difficulty
        session.setDifficulty(nextDifficulty);

        // Save updated session
        interviewSessionRepository.save(session);

        return nextDifficulty;
    }
}