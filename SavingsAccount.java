package main.java;
import java.math.BigDecimal;

public class SavingsAccount extends BankAccount {

    private static final BigDecimal MINIMUM_BALANCE = new BigDecimal("1000");

    private static final BigDecimal INTEREST_RATE = new BigDecimal("0.04");

    public SavingsAccount(String accountNumber, String accountHolder,
            BigDecimal initialBalance) {

        super(accountNumber, accountHolder, initialBalance);

        if (initialBalance.compareTo(MINIMUM_BALANCE) < 0) {
            throw new IllegalArgumentException(
                    "Savings account requires a minimum balance of 1000.");
        }
    }

    @Override
    public void withdraw(BigDecimal amount)
            throws InsufficientFundsException {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be positive.");
        }

        BigDecimal remainingBalance = balance.subtract(amount);

        if (remainingBalance.compareTo(MINIMUM_BALANCE) < 0) {
            throw new InsufficientFundsException(
                    "Withdrawal denied! Minimum balance of 1000 must be maintained.");
        }

        balance = remainingBalance;

        transactions.add(new Transaction("WITHDRAWAL", amount, balance));

        System.out.println("Withdrawal successful!");
    }

    public void applyInterest() {

        BigDecimal interest = balance.multiply(INTEREST_RATE);

        balance = balance.add(interest);

        transactions.add(new Transaction("INTEREST", interest, balance));

        System.out.println("Interest added: " + interest);
    }
}