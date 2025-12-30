package application.usecases;

import application.dto.TaskResponse;
import application.ports.TaskRepository;
import domain.value_objects.TaskStatus;

import java.util.List;
import java.util.stream.Collectors;

public class GetTasksByStatusUseCase {

    private final TaskRepository repository;

    public GetTasksByStatusUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public List<TaskResponse> execute(TaskStatus status) {
        return repository.findByStatus(status)
                .stream()
                .map(TaskResponse::new)
                .collect(Collectors.toList());
    }
}
