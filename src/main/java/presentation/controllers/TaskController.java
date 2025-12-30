package presentation.controllers;

import application.dto.CreateTaskRequest;
import application.usecases.*;
import domain.value_objects.TaskStatus;
import presentation.input.InputReader;
import presentation.views.TaskView;

public class TaskController {
    private final CreateTaskUseCase createTask;
    private final UpdateTaskStatusUseCase updateStatus;
    private final GetTasksByStatusUseCase getTasks;
    private final DeleteTaskUseCase deleteTask;
    private final TaskView view;
    private final InputReader input;

    public TaskController(
            CreateTaskUseCase createTask,
            UpdateTaskStatusUseCase updateStatus,
            GetTasksByStatusUseCase getTasks,
            DeleteTaskUseCase deleteTask,
            TaskView view,
            InputReader input
    ) {
        this.createTask = createTask;
        this.updateStatus = updateStatus;
        this.getTasks = getTasks;
        this.deleteTask = deleteTask;
        this.view = view;
        this.input = input;
    }

    public void handleCreateTask() {
        try {
            String title = input.readString("Title: ");
            String description = input.readString("Description: ");

            createTask.execute(
                    new CreateTaskRequest(title, description, TaskStatus.TODO)
            );

            view.showSuccess("Task created ");
        } catch (Exception e) {
            view.showError("Failed to create task: " + e.getMessage());
        }
    }

    public void handleViewTasks() {
        try {
            TaskStatus status = input.readStatus("Status (TODO/DOING/DONE): ");
            var tasks = getTasks.execute(status);
            view.showTasks(tasks);
        } catch (Exception e) {
            view.showError("Failed to retrieve tasks: " + e.getMessage());
        }
    }

    public void handleUpdateStatus() {
        try {
            String id = input.readString("Task ID: ");
            TaskStatus newStatus = input.readStatus("New status (TODO/DOING/DONE): ");

            updateStatus.execute(id, newStatus);
            view.showSuccess("Task status updated");
        } catch (Exception e) {
            view.showError("Failed to update task: " + e.getMessage());
        }
    }

    public void handleDeleteTask() {
        try {
            String id = input.readString("Task ID: ");
            deleteTask.execute(id);
            view.showSuccess("Task deleted");
        } catch (Exception e) {
            view.showError("Failed to delete task: " + e.getMessage());
        }
    }
}