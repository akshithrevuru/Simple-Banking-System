
package app;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Simple Banking System (Java Project) ===");
        System.out.print("Enter account holder name: ");
        String name = sc.nextLine().trim();
        BigDecimal opening = readMoney(sc, "Enter opening balance: ");
        Account acc = new Account(name, opening);
        System.out.println("\nWelcome, " + acc.getHolderName() + "!");
        System.out.println("Your starting balance is: " + acc.getBalance() + "\n");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt(sc, "Choose an option: ");
            try {
                switch (choice) {
                    case 1 -> doDeposit(sc, acc);
                    case 2 -> doWithdraw(sc, acc);
                    case 3 -> showBalance(acc);
                    case 4 -> showTransactions(acc);
                    case 5 -> {
                        System.out.println("Thank you for using Simple Banking System!");
                        running = false;
                    }
                    default -> System.out.println("Invalid choice. Please choose 1–5.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("⚠ " + e.getMessage());
            }
            System.out.println();
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("""
                -------- MENU --------
                1) Deposit
                2) Withdraw
                3) Check Balance
                4) Show last 5 transactions
                5) Exit
                """);
    }

    private static void doDeposit(Scanner sc, Account acc) {
        BigDecimal amt = readMoney(sc, "Enter amount to deposit: ");
        acc.deposit(amt);
        System.out.println("Deposited " + amt + ". New balance: " + acc.getBalance());
    }

    private static void doWithdraw(Scanner sc, Account acc) {
        BigDecimal amt = readMoney(sc, "Enter amount to withdraw: ");
        acc.withdraw(amt);
        System.out.println("Withdrew " + amt + ". New balance: " + acc.getBalance());
    }

    private static void showBalance(Account acc) {
        System.out.println("Current balance: " + acc.getBalance());
    }

    private static void showTransactions(Account acc) {
        Transaction[] recent = acc.getRecentTransactions();
        if (recent.length == 0) {
            System.out.println("No transactions yet.");
            return;
        }
        System.out.println("Recent transactions (newest first):");
        for (Transaction t : recent) {
            System.out.println("• " + t);
        }
    }

    private static BigDecimal readMoney(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                BigDecimal n = new BigDecimal(sc.nextLine().trim());
                if (n.compareTo(BigDecimal.ZERO) < 0) {
                    System.out.println("Amount cannot be negative.");
                    continue;
                }
                return n.setScale(2, BigDecimal.ROUND_HALF_UP);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer.");
            }
        }
    }
}
