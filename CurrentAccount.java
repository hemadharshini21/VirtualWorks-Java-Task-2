package main.java;

import java.math.BigDecimal;

public class CurrentAccount extends BankAccount {

    private static final BigDecimal OVERDRAFT_LIMIT = new BigDecimal("10000");

    public CurrentAccount(String accountNumber, String accountHolder,
            BigDecimal initialBalance) {

        super(accountNumber, accountHolder, initialBalance);
    }

    @Override
    public void withdraw(BigDecimal amount)
            throws InsufficientFundsException {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be positive.");
        }

        BigDecimal remainingBalance = balance.subtract(amount);

        BigDecimal minimumAllowedBalance = OVERDRAFT_LIMIT.negate();

        if (remainingBalance.compareTo(minimumAllowedBalance) < 0) {

            throw new InsufficientFundsException(
                    "Withdrawal denied! Overdraft limit exceeded.");
        }

        balance = remainingBalance;

        transactions.add(new Transaction("WITHDRAWAL", amount, balance));

        System.out.println("Withdrawal successful!");
    }
}