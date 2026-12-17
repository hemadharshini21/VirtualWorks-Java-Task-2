package main.java;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public abstract class BankAccount {

    protected String accountNumber;
    protected String accountHolder;
    protected BigDecimal balance;

    protected List<Transaction> transactions;

    public BankAccount(String accountNumber, String accountHolder,
            BigDecimal initialBalance) {

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;

        this.transactions = new ArrayList<>();

        transactions.add(new Transaction("ACCOUNT CREATED",
                initialBalance, balance));
    }

    // Deposit money
    public void deposit(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }

        balance = balance.add(amount);

        transactions.add(new Transaction("DEPOSIT", amount, balance));

        System.out.println("Deposit successful!");
    }

    // Withdraw money
    public abstract void withdraw(BigDecimal amount)
            throws InsufficientFundsException;

    // Display balance
    public void displayBalance() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: " + balance);
    }

    // Display transaction history
    public void displayTransactionHistory() {

        System.out.println("\n----- Transaction History -----");

        for (Transaction transaction : transactions) {
            transaction.display();
        }
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void transferTo(BankAccount target, BigDecimal amount)
            throws InsufficientFundsException {

        if (target == null || target == this) {
            throw new IllegalArgumentException("Invalid target account.");
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive.");
        }

        // Validate and withdraw from source account
        withdraw(amount);

        // Replace the normal withdrawal history entry
        transactions.remove(transactions.size() - 1);

        transactions.add(new Transaction("TRANSFER_OUT", amount, balance));

        // Add money to destination account
        target.balance = target.balance.add(amount);

        target.transactions.add(
                new Transaction("TRANSFER_IN", amount, target.balance));

        System.out.println("Transfer successful!");
    }

}