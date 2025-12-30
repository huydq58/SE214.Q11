package presentation.views;

import application.dto.TaskResponse;
import java.util.List;

public class ConsoleTaskView implements TaskView {

    @Override
    public void showMenu() {
        System.out.println("\n===== PERSONAL TASK MANAGER =====");
        System.out.println("1. Add task");
        System.out.println("2. View tasks by status");
        System.out.println("3. Update task status");
        System.out.println("4. Delete task");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    @Override
    public void showTasks(List<TaskResponse> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        tasks.forEach(task ->
                System.out.println(String.format("%s | %s | %s",
                        task.id, task.title, task.status))
        );
    }

    @Override
    public void showSuccess(String message) {
        System.out.println("✓ " + message);
    }

    @Override
    public void showError(String message) {
        System.out.println("✗ " + message);
    }

    @Override
    public void showInfo(String message) {
        System.out.println("ℹ " + message);
    }
}