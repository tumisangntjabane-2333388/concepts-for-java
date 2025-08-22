package Hellojava;

import java.util.Scanner;

public class HelloJava {

    // Added class variables to track balance and PIN attempts
    private static int balance = 1000; // Starting balance
    private static final int CORRECT_PIN = 1234; // Default PIN
    private static int attemptsRemaining = 3; // PIN attempts counter

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Added PIN verification loop
        boolean authenticated = false;
        while (attemptsRemaining > 0 && !authenticated) {
            System.out.println("_________________________________");
            System.out.println("Welcome to the ATM\n");
            System.out.print("Please enter your PIN: ");
            int enteredPin = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (enteredPin == CORRECT_PIN) {
                authenticated = true;
            } else {
                attemptsRemaining--;
                System.out.println("Incorrect PIN. Attempts remaining: " + attemptsRemaining);
            }
        }

        if (!authenticated) {
            System.out.println("Too many incorrect attempts. Your card is blocked.");
            return;
        }

        // Main menu loop
        boolean exit = false;
        while (!exit) {
            System.out.println("_________________________________");
            System.out.println("Select any of the options below:");
            System.out.println("1. Check balance");
            System.out.println("2. Deposit money");
            System.out.println("3. Withdraw money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    checkBalance();
                    break;
                case "2":
                    depositMoney(scanner);
                    break;
                case "3":
                    withdrawMoney(scanner);
                    break;
                case "4":
                    exit = true;
                    System.out.println("Thank you for using our ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }

    // Improved methods with actual functionality
    static void checkBalance() {
        System.out.println("Your current balance is: $" + balance);
    }

    static void depositMoney(Scanner scanner) {
        System.out.print("Enter amount to deposit: $");
        try {
            int amount = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (amount > 0) {
                balance += amount;
                System.out.println("$" + amount + " deposited successfully.");
                System.out.println("New balance: $" + balance);
            } else {
                System.out.println("Invalid amount. Please enter a positive number.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter numbers only.");
            scanner.nextLine(); // Clear the invalid input
        }
    }

    static void withdrawMoney(Scanner scanner) {
        System.out.print("Enter amount to withdraw: $");
        try {
            int amount = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (amount <= 0) {
                System.out.println("Invalid amount. Please enter a positive number.");
            } else if (amount > balance) {
                System.out.println("Insufficient funds. Your balance is $" + balance);
            } else {
                balance -= amount;
                System.out.println("$" + amount + " withdrawn successfully.");
                System.out.println("Remaining balance: $" + balance);
            }
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter numbers only.");
            scanner.nextLine(); // Clear the invalid input
        }
    }
}
