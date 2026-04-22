package banking_system;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Bank {

    private final Map<String, Account> accounts;

    public Bank() {
        this.accounts = FileHandler.loadAccounts();
    }

    public Account createAccount(String name, String password, double initialBalance)
            throws IOException {
        if (!Utils.isValidName(name)) {
            throw new IllegalArgumentException("Invalid name. Use letters and spaces only.");
        }
        if (!Utils.isValidPassword(password)) {
            throw new IllegalArgumentException("Password must be at least 4 characters.");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        String accNum;
        do {
            accNum = Utils.generateAccountNumber();
        } while (accounts.containsKey(accNum));

        Account account = new Account(accNum, name, password, initialBalance);
        accounts.put(accNum, account);
        saveData();
        return account;
    }

    public Account authenticate(String accountNumber, String password) {
        Account account = accounts.get(accountNumber);
        if (account != null && account.validatePassword(password)) {
            return account;
        }
        return null;
    }

    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public void deposit(String accountNumber, double amount) throws IOException {
        Account account = getAccountOrThrow(accountNumber);
        account.deposit(amount);
        saveData();
    }

    public void withdraw(String accountNumber, double amount) throws IOException {
        Account account = getAccountOrThrow(accountNumber);
        account.withdraw(amount);
        saveData();
    }

    private Account getAccountOrThrow(String accountNumber) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found: " + accountNumber);
        }
        return account;
    }

    private void saveData() throws IOException {
        FileHandler.saveAccounts(accounts);
    }

    public int getTotalAccounts() {
        return accounts.size();
    }
}