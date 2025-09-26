import java.util.Scanner;

public class ATMSystem {
    private static double balance = 5000.0; // Initial balance
    private static final int PIN = 1234;    // Default PIN

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter ATM PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin != PIN) {
            System.out.println("❌ Invalid PIN! Exiting...");
            return;
        }

        while (true) {
            System.out.println("\n----- ATM Menu -----");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose Option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> checkBalance();
                case 2 -> deposit(sc);
                case 3 -> withdraw(sc);
                case 4 -> {
                    System.out.println("Thank you for using ATM!");
                    return;
                }
                default -> System.out.println("❌ Invalid Option!");
            }
        }
    }

    public static void checkBalance() {
        System.out.println("💰 Current Balance: " + balance);
    }

    public static void deposit(Scanner sc) {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();
        if (amount > 0) {
            balance += amount;
            System.out.println("✅ Deposited Successfully!");
        } else {
            System.out.println("❌ Invalid amount!");
        }
    }

    public static void withdraw(Scanner sc) {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("✅ Withdrawal Successful!");
        } else {
            System.out.println("❌ Insufficient balance or invalid amount!");
        }
    }
}