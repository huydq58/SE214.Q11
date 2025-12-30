package domain.entities;

import domain.value_objects.TaskId;
import domain.value_objects.TaskStatus;

import java.time.LocalDateTime;

public class Task {

    private final TaskId id;
    private final String title;
    private final String description;
    private TaskStatus status;
    private final LocalDateTime createdAt;

    public Task(String title, String description, TaskStatus status) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Task title must not be empty");
        }

        this.id = new TaskId();
        this.title = title;
        this.description = description;
        this.status = status;
        this.createdAt = LocalDateTime.now();
    }


    public void updateStatus(TaskStatus newStatus) {
        if (this.status == TaskStatus.DONE && newStatus == TaskStatus.TODO) {
            throw new IllegalStateException("Cannot move task from DONE back to TODO");
        }
        this.status = newStatus;
    }

    // Getters
    public TaskId getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public TaskStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
