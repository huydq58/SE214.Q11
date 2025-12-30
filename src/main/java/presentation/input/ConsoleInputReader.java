package presentation.input;

import domain.value_objects.TaskStatus;
import java.util.Scanner;

public class ConsoleInputReader implements InputReader {
    private final Scanner scanner;

    public ConsoleInputReader() {
        this.scanner = new Scanner(System.in);
    }

    @Override
    public int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("✗ Please enter a valid number");
            }
        }
    }

    @Override
    public String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    @Override
    public TaskStatus readStatus(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return TaskStatus.valueOf(scanner.nextLine().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("✗ Invalid status. Use: TODO, DOING, or DONE");
            }
        }
    }

    @Override
    public void close() {
        scanner.close();
    }
}