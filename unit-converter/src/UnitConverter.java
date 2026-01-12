import java.util.Scanner;

public class UnitConverter {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            showMenu();
            int choice = getChoice();
            switch (choice) {
                case 1 -> convertLength();
                case 2 -> convertWeight();
                case 3 -> convertTemperature();
                case 4 -> exit = true;
                default -> System.out.println("Invalid choice! Try again.");
            }
        }

        System.out.println("Exiting Unit Converter... Goodbye!");
    }

    private static void showMenu() {
        System.out.println("\n--- Unit Converter Menu ---");
        System.out.println("1. Length Conversion");
        System.out.println("2. Weight Conversion");
        System.out.println("3. Temperature Conversion");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int getChoice() {
        return scanner.hasNextInt() ? scanner.nextInt() : -1;
    }

    private static void convertLength() {
        System.out.println("\n--- Length Conversion ---");
        System.out.println("1. Meters to Kilometers");
        System.out.println("2. Kilometers to Miles");
        System.out.println("3. Miles to Meters");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();

        System.out.print("Enter value: ");
        double value = scanner.nextDouble();
        double result;

        switch (choice) {
            case 1 -> {
                result = value / 1000;
                System.out.println(value + " meters = " + result + " kilometers");
            }
            case 2 -> {
                result = value * 0.621371;
                System.out.println(value + " kilometers = " + result + " miles");
            }
            case 3 -> {
                result = value * 1609.34;
                System.out.println(value + " miles = " + result + " meters");
            }
            default -> System.out.println("Invalid choice!");
        }
    }

    private static void convertWeight() {
        System.out.println("\n--- Weight Conversion ---");
        System.out.println("1. Kilograms to Grams");
        System.out.println("2. Kilograms to Pounds");
        System.out.println("3. Pounds to Kilograms");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();

        System.out.print("Enter value: ");
        double value = scanner.nextDouble();
        double result;

        switch (choice) {
            case 1 -> {
                result = value * 1000;
                System.out.println(value + " kg = " + result + " grams");
            }
            case 2 -> {
                result = value * 2.20462;
                System.out.println(value + " kg = " + result + " pounds");
            }
            case 3 -> {
                result = value / 2.20462;
                System.out.println(value + " pounds = " + result + " kg");
            }
            default -> System.out.println("Invalid choice!");
        }
    }

    private static void convertTemperature() {
        System.out.println("\n--- Temperature Conversion ---");
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.println("3. Celsius to Kelvin");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();

        System.out.print("Enter value: ");
        double value = scanner.nextDouble();
        double result;

        switch (choice) {
            case 1 -> {
                result = (value * 9/5) + 32;
                System.out.println(value + "°C = " + result + "°F");
            }
            case 2 -> {
                result = (value - 32) * 5/9;
                System.out.println(value + "°F = " + result + "°C");
            }
            case 3 -> {
                result = value + 273.15;
                System.out.println(value + "°C = " + result + " K");
            }
            default -> System.out.println("Invalid choice!");
        }
    }
}
