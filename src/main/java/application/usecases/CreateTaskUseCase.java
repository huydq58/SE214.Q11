package application.usecases;

import application.dto.CreateTaskRequest;
import application.ports.TaskRepository;
import domain.entities.Task;

public class CreateTaskUseCase {

    private final TaskRepository repository;

    public CreateTaskUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public void execute(CreateTaskRequest request) {
        Task task = new Task(
                request.title,
                request.description,
                request.status
        );
        repository.save(task);
    }

}
