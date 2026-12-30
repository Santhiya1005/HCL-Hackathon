package com.sprint.review.service;

import com.sprint.review.model.Sprint;
import org.springframework.stereotype.Service;

@Service
public class SprintService {

    public Sprint getSprintReview() {
        return new Sprint(
                3,
                "Completed",
                "All planned API endpoints were demonstrated using Swagger."
        );
    }

    public String getRetrospective() {
        return "What went well: API development and Swagger testing.\n"
                + "What to improve: Better time management and test coverage.";
    }

    public String getSprintFourBacklog() {
        return "1. Improve API validation\n"
                + "2. Add unit and integration tests\n"
                + "3. Improve exception handling\n"
                + "4. Review security and performance";
    }

    public String getDemoQuestions() {
        return "Q1: What is Swagger?\n"
                + "Answer: Swagger provides interactive API documentation "
                + "and allows us to test endpoints.\n\n"
                + "Q2: What is a sprint retrospective?\n"
                + "Answer: It is a meeting where the team discusses "
                + "what went well and what needs improvement.";
    }
}
