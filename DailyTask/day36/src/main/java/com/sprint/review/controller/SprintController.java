package com.sprint.review.controller;

import com.sprint.review.model.Sprint;
import com.sprint.review.service.SprintService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sprint")
public class SprintController {

    private final SprintService sprintService;

    public SprintController(SprintService sprintService) {
        this.sprintService = sprintService;
    }

    @GetMapping("/review")
    public Sprint review() {
        return sprintService.getSprintReview();
    }

    @GetMapping("/retrospective")
    public String retrospective() {
        return sprintService.getRetrospective();
    }

    @GetMapping("/backlog")
    public String backlog() {
        return sprintService.getSprintFourBacklog();
    }

    @GetMapping("/questions")
    public String questions() {
        return sprintService.getDemoQuestions();
    }

    @GetMapping("/health")
    public String health() {
        return "Sprint Review API is running successfully";
    }
}
