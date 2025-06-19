import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class Bank {
    private Map<String, Account> accounts;
    private static final String DATA_FILE = "accounts.dat";

    public Bank() {
        accounts = loadAccounts();
        if (accounts == null) {
            accounts = new HashMap<>();
        }
    }

    public void createAccount(String accountNumber, String ownerName) {
        if (accounts.containsKey(accountNumber)) {
            System.out.println("Account with this number already exists.");
            return;
        }
        Account acc = new Account(accountNumber, ownerName);
        accounts.put(accountNumber, acc);
        saveAccounts();
        System.out.println("Account created successfully.");
    }

    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public void deposit(String accountNumber, double amount) {
        Account acc = accounts.get(accountNumber);
        if (acc != null) {
            acc.deposit(amount);
            saveAccounts();
        } else {
            System.out.println("Account not found.");
        }
    }

    public void withdraw(String accountNumber, double amount) {
        Account acc = accounts.get(accountNumber);
        if (acc != null) {
            if (acc.withdraw(amount)) {
                saveAccounts();
            }
        } else {
            System.out.println("Account not found.");
        }
    }

    public void printTransactionHistory(String accountNumber) {
        Account acc = accounts.get(accountNumber);
        if (acc != null) {
            System.out.println("Transaction History for Account " + accountNumber + ":");
            for (String record : acc.getTransactionHistory()) {
                System.out.println(record);
            }
        } else {
            System.out.println("Account not found.");
        }
    }

    @SuppressWarnings("unchecked")
    private Map<String, Account> loadAccounts() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            return (Map<String, Account>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return null; // File might not exist initially
        }
    }

    private void saveAccounts() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(accounts);
        } catch (IOException e) {
            System.out.println("Error saving accounts data.");
        }
    }
}
