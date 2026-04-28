package com.vchada.agentictodo;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@SpringBootApplication
public class AgenticTodoApplication {
    public static void main(String[] args) {
        SpringApplication.run(AgenticTodoApplication.class, args);
    }
}

@RestController
@RequestMapping("/api")
class TodoController {
    private final List<Task> tasks = new ArrayList<>();

    @GetMapping("/tasks")
    List<Task> tasks() {
        return tasks;
    }

    @PostMapping("/tasks")
    Task create(@Valid @RequestBody TaskRequest request) {
        Task task = new Task(UUID.randomUUID().toString(), request.title(), "OPEN", LocalDate.now().plusDays(1));
        tasks.add(task);
        return task;
    }

    @PostMapping("/copilot/plan")
    Plan plan(@Valid @RequestBody GoalRequest request) {
        String goal = request.goal();
        return new Plan(goal, List.of(
                "Clarify the success criteria for " + goal,
                "Create the smallest first task and mark it high priority",
                "Schedule a review checkpoint for tomorrow",
                "Identify one blocker and one dependency"
        ), "Draft only. User approval should create the tasks.");
    }

    record Task(String id, String title, String status, LocalDate dueDate) {
    }

    record TaskRequest(@NotBlank String title) {
    }

    record GoalRequest(@NotBlank String goal) {
    }

    record Plan(String goal, List<String> proposedTasks, String guardrail) {
    }
}
