package org.example.session2.controller;

import org.example.session2.entity.Task;
import org.example.session2.service.TaskService;
import org.example.session2.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;
    private final UserService userService;

    public TaskController(TaskService taskService, UserService userService) {
        this.taskService = taskService;
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks(
            @RequestParam(required = false) String search) {

        List<Task> tasks = taskService.findAllTasks();

        if (search != null && !search.trim().isEmpty()) {
            String searchLower = search.trim().toLowerCase();
            tasks = tasks.stream()
                    .filter(task -> task.getTitle().toLowerCase().contains(searchLower))
                    .collect(Collectors.toList());
        }

        return ResponseEntity.ok(tasks);
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task newTask) {
        if (newTask.getAssignedTo() == null) {
            return ResponseEntity.badRequest().build();
        }

        boolean userExists = userService.findUserById(newTask.getAssignedTo()).isPresent();

        if (!userExists) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        Task created = taskService.createTask(newTask);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Task> partialUpdateTask(
            @PathVariable Long id,
            @RequestBody Task updates) {

        Optional<Task> updatedOpt = taskService.updateTask(id, updates);

        return updatedOpt.map(ResponseEntity::ok)
                .orElseGet(ResponseEntity.notFound()::build);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> replaceTask(
            @PathVariable Long id,
            @RequestBody Task newTask) {

        if (newTask.getAssignedTo() != null) {
            if (userService.findUserById(newTask.getAssignedTo()).isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
        }

        Optional<Task> updatedOpt = taskService.updateTask(id, newTask);

        return updatedOpt.map(ResponseEntity::ok)
                .orElseGet(ResponseEntity.notFound()::build);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        Optional<Task> deleted = taskService.deleteTask(id);

        return deleted.map(t -> ResponseEntity.noContent().<Void>build())
                .orElseGet(ResponseEntity.notFound()::build);
    }
}