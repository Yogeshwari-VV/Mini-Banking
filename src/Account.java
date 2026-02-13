import java.util.ArrayList;
import java.util.List;

public class Account {
    private String name;
    private int accountNumber;
    private double balance;
    private List<String> transactionHistory;

    // Constructor
    public Account(String name, int accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with balance: " + balance);
    }

    // Deposit method with validation
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add("Deposited: " + amount + " | Balance: " + balance);
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw method with validation
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdrawn: " + amount + " | Balance: " + balance);
            System.out.println("Withdrawal successful!");
        } else {
            System.out.println("Invalid or insufficient funds!");
        }
    }

    public void printTransactions() {
        System.out.println("\nTransaction History for " + name + " (Acc: " + accountNumber + ")");
        for (String t : transactionHistory) {
            System.out.println(t);
        }
    }

    // Getters
    public double getBalance() { return balance; }
    public int getAccountNumber() { return accountNumber; }
    public String getName() { return name; }
}
