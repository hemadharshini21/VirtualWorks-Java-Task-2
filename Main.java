package main.java;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Map<String, BankAccount> accounts = new HashMap<>();

        // Creating sample accounts.
        accounts.put(
                "101",
                new SavingsAccount(
                        "101",
                        "Sanjay",
                        new BigDecimal("5000")));

        accounts.put(
                "102",
                new CurrentAccount(
                        "102",
                        "Priya",
                        new BigDecimal("2000")));

        int choice;

        do {

            System.out.println("\n===== BANK ACCOUNT SYSTEM =====");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Apply Interest");
            System.out.println("5. View Transaction History");
            System.out.println("6. Transfer Money");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();

                if (choice == 7) {
                    System.out.println("Thank you for using our bank!");
                    break;
                }

                if (choice < 1 || choice > 7) {
                    System.out.println("Invalid choice!");
                    continue;
                }

                System.out.print("Enter account number: ");
                String accountNumber = scanner.next();

                BankAccount account = accounts.get(accountNumber);

                if (account == null) {
                    System.out.println("Account not found!");
                    continue;
                }

                switch (choice) {

                    case 1:

                        System.out.print("Enter deposit amount: ");
                        BigDecimal depositAmount = scanner.nextBigDecimal();

                        account.deposit(depositAmount);

                        break;

                    case 2:

                        System.out.print("Enter withdrawal amount: ");
                        BigDecimal withdrawalAmount = scanner.nextBigDecimal();

                        account.withdraw(withdrawalAmount);

                        break;

                    case 3:

                        account.displayBalance();

                        break;

                    case 4:

                        if (account instanceof SavingsAccount) {

                            SavingsAccount savings = (SavingsAccount) account;

                            savings.applyInterest();

                        } else {

                            System.out.println(
                                    "Interest is available only for Savings Accounts.");
                        }

                        break;

                    case 5:

                        account.displayTransactionHistory();

                        break;

                    case 6:

                        System.out.print(
                                "Enter destination account number: ");

                        String destinationNumber = scanner.next();

                        BankAccount destination = accounts.get(destinationNumber);

                        if (destination == null) {
                            System.out.println("Destination account not found!");
                            break;
                        }

                        System.out.print("Enter transfer amount: ");
                        BigDecimal transferAmount = scanner.nextBigDecimal();

                        account.transferTo(destination, transferAmount);

                        break;
                }

            } catch (IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());

                choice = 0;

            } catch (InsufficientFundsException e) {

                System.out.println("Transaction Failed: " + e.getMessage());

                choice = 0;

            } catch (Exception e) {

                System.out.println("Invalid input! Please enter a valid value.");

                scanner.nextLine();

                choice = 0;
            }

        } while (true);

        scanner.close();
    }
}