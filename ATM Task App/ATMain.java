import java.util.Scanner;

public class ATMain {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Account account = new Account(1000.00, "1234");
        
        System.out.println("===== ATM Simulation Started =====");

        int attempts = 0;
        while (attempts < 3) {
            System.out.print("\nWelcome! Please enter your PIN: ");
            String enteredPin = scanner.nextLine();
            if (account.validatePin(enteredPin)) {
                System.out.println("PIN accepted.");
                break;
            } else {
                attempts++;
                System.out.println("Invalid PIN. " + (3 - attempts) + " attempts remaining.");
            }
        }
        if (attempts == 3) {
            System.out.println("Too many failed attempts. Your card is blocked!");
            return;
        }

        // Main Menu
        while (true) {
            System.out.println("\n--- ATM Main Menu ---");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Select an option (1-4): ");
            
            String choice = scanner.nextLine();
            double amount = 0;

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Enter amount to withdraw: $");
                        amount = Double.parseDouble(scanner.nextLine());
                        if (account.withdraw(amount)) {
                            System.out.printf("Dispensing $%.2f%n", amount);
                            System.out.printf("New Balance: $%.2f%n", account.getBalance());
                        } else {
                            System.out.println("Transaction failed: Invalid amount.");
                        }
                        break;
                    case "2":
                        System.out.print("Enter amount to deposit: $");
                        amount = Double.parseDouble(scanner.nextLine());
                        account.deposit(amount);
                        System.out.printf("Deposit successful. New Balance: $%.2f%n", account.getBalance());
                        break;
                    case "3":
                        System.out.printf("Your current account balance is: $%.2f%n", account.getBalance());
                        break;
                    case "4":
                        System.out.println("\nThank you for using the ATM. Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid option. Please choose 1, 2, 3, or 4.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number for the amount.");
            }
        }
    }
}