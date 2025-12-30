package infrastructure;

import application.ports.TaskRepository;
import domain.entities.Task;
import domain.value_objects.TaskId;
import domain.value_objects.TaskStatus;

import java.util.*;

public class InMemoryTaskRepository implements TaskRepository {

    private final Map<TaskId, Task> storage = new HashMap<>();

    @Override
    public void save(Task task) {
        storage.put(task.getId(), task);
    }

    @Override
    public Optional<Task> findById(TaskId id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Task> findByStatus(TaskStatus status) {
        return storage.values().stream()
                .filter(t -> t.getStatus() == status)
                .toList();
    }

    @Override
    public void delete(TaskId id) {
        storage.remove(id);
    }
}
