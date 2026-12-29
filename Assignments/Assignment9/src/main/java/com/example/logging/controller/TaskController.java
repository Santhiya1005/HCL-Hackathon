package com.example.logging.controller;

import com.example.logging.dto.TaskRequest;
import com.example.logging.service.TaskService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private static final Logger logger =
            LoggerFactory.getLogger(TaskController.class);

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<String> createTask(
            @Valid @RequestBody TaskRequest request) {

        logger.info("Received task creation request");
        return ResponseEntity.ok(taskService.createTask(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getTask(@PathVariable int id) {
        logger.info("Received task retrieval request");
        return ResponseEntity.ok(taskService.getTask(id));
    }
}
