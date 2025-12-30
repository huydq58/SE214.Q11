import infrastructure.di.DependencyContainer;
import presentation.controllers.TaskController;
import presentation.input.InputReader;
import presentation.views.TaskView;

public class Main {
    public static void main(String[] args) {
        DependencyContainer container = DependencyContainer.getInstance();

        TaskController controller = container.getTaskController();
        TaskView view = container.getTaskView();
        InputReader input = container.getInputReader();

        boolean running = true;

        while (running) {
            view.showMenu();
            int choice = input.readInt("");

            switch (choice) {
                case 1 -> controller.handleCreateTask();
                case 2 -> controller.handleViewTasks();
                case 3 -> controller.handleUpdateStatus();
                case 4 -> controller.handleDeleteTask();
                case 0 -> {
                    view.showInfo("Goodbye!");
                    running = false;
                }
                default -> view.showError("Invalid choice");
            }
        }

        input.close();
    }
}