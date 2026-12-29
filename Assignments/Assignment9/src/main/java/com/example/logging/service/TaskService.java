package com.example.logging.service;

import com.example.logging.dto.TaskRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private static final Logger logger =
            LoggerFactory.getLogger(TaskService.class);

    public String createTask(TaskRequest request) {
        logger.info("Task creation started");

        String result = "Task created successfully: " + request.name();

        logger.info("Task creation completed successfully");
        return result;
    }

    public String getTask(int id) {
        logger.debug("Fetching task with ID: {}", id);

        if (id <= 0) {
            throw new IllegalArgumentException("Invalid task ID");
        }

        if (id == 500) {
            throw new IllegalStateException("Simulated service failure");
        }

        return "Task details for ID: " + id;
    }
}
