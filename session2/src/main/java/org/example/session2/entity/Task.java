package org.example.session2.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Task {
    private Long id;
    private String title;
    private String description;
    private String priority;
    private String status;
    private Long assignedTo;

    public Task() {}

    public Task(Long id, String title, String description, String priority, Long assignedTo) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.assignedTo = assignedTo;
    }
}