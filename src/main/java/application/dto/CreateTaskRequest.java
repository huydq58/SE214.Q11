package application.dto;

import domain.value_objects.TaskStatus;

public class CreateTaskRequest {
    public final String title;
    public final String description;
    public final TaskStatus status;

    public CreateTaskRequest(String title, String description, TaskStatus status) {
        this.title = title;
        this.description = description;
        this.status = status;
    }
}


