package main.java;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private LocalDateTime dateTime;
    private String type;
    private BigDecimal amount;
    private BigDecimal balanceAfter;

    public Transaction(String type, BigDecimal amount, BigDecimal balanceAfter) {
        this.dateTime = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    public void display() {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println("Date: " + dateTime.format(formatter));
        System.out.println("Type: " + type);
        System.out.println("Amount: " + amount);
        System.out.println("Balance: " + balanceAfter);
        System.out.println("-------------------------");
    }
}