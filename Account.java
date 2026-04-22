package banking_system;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Account implements Serializable {

    private static final long serialVersionUID = 2L;

    private final String accountNumber;
    private final String name;
    private String password;
    private double balance;
    private final List<Transaction> transactions;

    public Account(String accountNumber, String name, String password, double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.name          = name;
        this.password      = password;
        this.balance       = initialBalance;
        this.transactions  = new ArrayList<>();
        transactions.add(new Transaction(Transaction.ACCOUNT_CREATED, initialBalance, balance));
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }
        balance += amount;
        transactions.add(new Transaction(Transaction.DEPOSIT, amount, balance));
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new IllegalArgumentException(
                String.format("Insufficient balance. Available: %.2f, Requested: %.2f", balance, amount));
        }
        balance -= amount;
        transactions.add(new Transaction(Transaction.WITHDRAWAL, amount, balance));
    }

    public boolean validatePassword(String inputPassword) {
        return this.password != null && this.password.equals(inputPassword);
    }

    public String getAccountNumber()           { return accountNumber; }
    public String getName()                    { return name; }
    public double getBalance()                 { return balance; }
    public List<Transaction> getTransactions() { return transactions; }

    @Override
    public String toString() {
        return String.format("Account[%s | %s | Balance: %.2f]", accountNumber, name, balance);
    }
}