package application.dto;

import domain.entities.Task;

public class TaskResponse {
    public final String id;
    public final String title;
    public final String description;
    public final String status;

    public TaskResponse(Task task) {
        this.id = task.getId().getValue();
        this.title = task.getTitle();
        this.description = task.getDescription();
        this.status = task.getStatus().name();
    }
}
