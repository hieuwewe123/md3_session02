package org.example.session2.service;

import org.example.session2.entity.Task;
import org.example.session2.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> findAllTasks() {
        return taskRepository.findAll();
    }

    public Task createTask(Task task) {
        taskRepository.save(task);
        return task;
    }

    public Optional<Task> updateTask(Long id, Task updatedTask) {
        return taskRepository.save(id, updatedTask);
    }

    public Optional<Task> deleteTask(Long id) {
        return taskRepository.deleteById(id);
    }

    public Optional<Task> findTaskById(Long id) {
        return taskRepository.findById(id);
    }
}