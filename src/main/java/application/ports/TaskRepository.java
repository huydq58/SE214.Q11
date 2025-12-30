package application.ports;

import domain.entities.Task;
import domain.value_objects.TaskId;
import domain.value_objects.TaskStatus;

import java.util.List;
import java.util.Optional;

public interface TaskRepository {
    void save(Task task);
    Optional<Task> findById(TaskId id);
    List<Task> findByStatus(TaskStatus status);
    void delete(TaskId id);
}
