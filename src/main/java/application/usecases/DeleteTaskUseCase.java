package application.usecases;

import application.ports.TaskRepository;
import domain.value_objects.TaskId;

public class DeleteTaskUseCase {

    private final TaskRepository repository;

    public DeleteTaskUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public void execute(String taskId) {
        repository.delete(new TaskId(taskId));
    }
}
