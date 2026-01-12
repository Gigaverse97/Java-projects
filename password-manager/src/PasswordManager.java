import java.util.HashMap;
import java.util.Scanner;

public class PasswordManager {

    private static HashMap<String, String> accounts = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            showMenu();
            int choice = getChoice();
            switch (choice) {
                case 1 -> addAccount();
                case 2 -> viewAccounts();
                case 3 -> deleteAccount();
                case 4 -> exit = true;
                default -> System.out.println("Invalid choice! Try again.");
            }
        }

        System.out.println("Exiting Password Manager... See you again!");
    }

    private static void showMenu() {
        System.out.println("\n--- Password Manager Menu ---");
        System.out.println("1. Add Account");
        System.out.println("2. View Accounts");
        System.out.println("3. Delete Account");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int getChoice() {
        return scanner.hasNextInt() ? scanner.nextInt() : -1;
    }

    private static void addAccount() {
        scanner.nextLine(); // consume leftover newline
        System.out.print("Enter account name (e.g., Gmail): ");
        String account = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        accounts.put(account, password);
        System.out.println("Account added successfully!");
    }

    private static void viewAccounts() {
        System.out.println("\n--- Stored Accounts ---");
        if (accounts.isEmpty()) {
            System.out.println("No accounts stored yet!");
        } else {
            accounts.forEach((account, password) ->
                System.out.println("Account: " + account + " | Password: " + password)
            );
        }
    }

    private static void deleteAccount() {
        scanner.nextLine(); // consume leftover newline
        System.out.print("Enter account name to delete: ");
        String account = scanner.nextLine();

        if (accounts.containsKey(account)) {
            accounts.remove(account);
            System.out.println("Account deleted successfully!");
        } else {
            System.out.println("Account not found!");
        }
    }
}
