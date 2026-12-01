from pydantic import BaseModel, Field
from typing import List, Optional, Literal


class QuestionEvaluation(BaseModel):
    question: str
    answer: str
    difficulty: str

    correctness: float = Field(ge=0, le=10)
    relevance: float = Field(ge=0, le=10)
    completeness: float = Field(ge=0, le=10)
    clarity: float = Field(ge=0, le=10)
    score: float = Field(ge=0, le=10)


class FeedbackRequest(BaseModel):
    interviewType: str
    topic: Optional[str] = None

    totalQuestions: int = Field(ge=1)
    answeredQuestions: int = Field(ge=1)
    evaluatedQuestions: int = Field(ge=1)

    averageCorrectness: float = Field(ge=0, le=10)
    averageRelevance: float = Field(ge=0, le=10)
    averageCompleteness: float = Field(ge=0, le=10)
    averageClarity: float = Field(ge=0, le=10)

    finalScore: float = Field(ge=0, le=100)

    evaluations: List[QuestionEvaluation] = Field(min_length=1)


class FeedbackResponse(BaseModel):
    overallFeedback: str
    strengths: List[str]
    weaknesses: List[str]
    improvementSuggestions: List[str]
    recommendedTopics: List[str]

    readinessLevel: Literal[
        "NOT_READY",
        "NEEDS_IMPROVEMENT",
        "INTERVIEW_READY",
        "HIGHLY_READY"
    ]
