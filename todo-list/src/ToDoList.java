import java.util.ArrayList;
import java.util.Scanner;

class Task {
    private String title;
    private boolean completed;

    public Task(String title) {
        this.title = title;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        this.completed = true;
    }


    @Override
    public String toString() {
        return (completed ? "[✔] " : "[ ] ") + title;
    }
}

public class ToDoList {

    private static ArrayList<Task> tasks = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            showMenu();
            int choice = getChoice();
            switch (choice) {
                case 1 -> addTask();
                case 2 -> markTaskCompleted();
                case 3 -> deleteTask();
                case 4 -> viewTasks();
                case 5 -> exit = true;
                default -> System.out.println("Invalid choice! Try again.");
            }
        }

        System.out.println("Exiting To-Do List... see you soon!");
    }

    private static void showMenu() {
        System.out.println("\n--- To-Do List Menu ---");
        System.out.println("1. Add Task");
        System.out.println("2. Mark Task Completed");
        System.out.println("3. Delete Task");
        System.out.println("4. View All Tasks");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int getChoice() {
        return scanner.hasNextInt() ? scanner.nextInt() : -1;
    }

    private static void addTask() {
        scanner.nextLine(); // consume leftover newline
        System.out.print("Enter task title: ");
        String title = scanner.nextLine();
        tasks.add(new Task(title));
        System.out.println("Task added successfully!");
    }

    private static void markTaskCompleted() {
        viewTasks();
        if (tasks.isEmpty()) return;

        System.out.print("Enter task number to mark completed: ");
        int taskNumber = scanner.nextInt();
        if (taskNumber >= 1 && taskNumber <= tasks.size()) {
            tasks.get(taskNumber - 1).markCompleted();
            System.out.println("Task marked as completed!");
        } else {
            System.out.println("Invalid task number!");
        }
    }

    private static void deleteTask() {
        viewTasks();
        if (tasks.isEmpty()) return;

        System.out.print("Enter task number to delete: ");
        int taskNumber = scanner.nextInt();
        if (taskNumber >= 1 && taskNumber <= tasks.size()) {
            tasks.remove(taskNumber - 1);
            System.out.println("Task deleted successfully!");
        } else {
            System.out.println("Invalid task number!");
        }
    }

    private static void viewTasks() {
        System.out.println("\n-- Your Tasks --");
        if (tasks.isEmpty()) {
            System.out.println("No tasks added yet!");
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
        }
    }
}
