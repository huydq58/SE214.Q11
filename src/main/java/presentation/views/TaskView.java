package presentation.views;

import application.dto.TaskResponse;
import java.util.List;

public interface TaskView {
    void showMenu();
    void showTasks(List<TaskResponse> tasks);
    void showSuccess(String message);
    void showError(String message);
    void showInfo(String message);
}