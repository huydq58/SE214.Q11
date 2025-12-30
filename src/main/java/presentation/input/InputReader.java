package presentation.input;

import domain.value_objects.TaskStatus;

public interface InputReader {
    int readInt(String prompt);
    String readString(String prompt);
    TaskStatus readStatus(String prompt);
    void close();
}