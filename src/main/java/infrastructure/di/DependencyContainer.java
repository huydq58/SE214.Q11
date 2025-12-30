package infrastructure.di;

import application.ports.TaskRepository;
import application.usecases.*;

import infrastructure.InMemoryTaskRepository;
import presentation.controllers.TaskController;
import presentation.input.ConsoleInputReader;
import presentation.input.InputReader;
import presentation.views.ConsoleTaskView;
import presentation.views.TaskView;

public class DependencyContainer {
    private static DependencyContainer instance;

    private final TaskRepository taskRepository;
    private final CreateTaskUseCase createTaskUseCase;
    private final UpdateTaskStatusUseCase updateStatusUseCase;
    private final GetTasksByStatusUseCase getTasksUseCase;
    private final DeleteTaskUseCase deleteTaskUseCase;
    private final TaskView taskView;
    private final InputReader inputReader;
    private final TaskController taskController;

    private DependencyContainer() {
        // Infrastructure
        this.taskRepository = new InMemoryTaskRepository();

        // Application
        this.createTaskUseCase = new CreateTaskUseCase(taskRepository);
        this.updateStatusUseCase = new UpdateTaskStatusUseCase(taskRepository);
        this.getTasksUseCase = new GetTasksByStatusUseCase(taskRepository);
        this.deleteTaskUseCase = new DeleteTaskUseCase(taskRepository);

        // Presentation
        this.taskView = new ConsoleTaskView();
        this.inputReader = new ConsoleInputReader();
        this.taskController = new TaskController(
                createTaskUseCase,
                updateStatusUseCase,
                getTasksUseCase,
                deleteTaskUseCase,
                taskView,
                inputReader
        );
    }

    public static DependencyContainer getInstance() {
        if (instance == null) {
            instance = new DependencyContainer();
        }
        return instance;
    }

    public TaskController getTaskController() {
        return taskController;
    }

    public InputReader getInputReader() {
        return inputReader;
    }

    public TaskView getTaskView() {
        return taskView;
    }
}