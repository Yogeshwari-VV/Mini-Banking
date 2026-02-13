import java.util.HashMap;
import java.util.Map;

public class Bank {
    private Map<Integer, Account> accounts = new HashMap<>();

    public void addAccount(Account acc) {
        accounts.put(acc.getAccountNumber(), acc);
    }

    public Account getAccount(int accNumber) {
        return accounts.get(accNumber);
    }

    public void transfer(int fromAcc, int toAcc, double amount) {
        Account sender = accounts.get(fromAcc);
        Account receiver = accounts.get(toAcc);

        if (sender != null && receiver != null && amount > 0 && sender.getBalance() >= amount) {
            sender.withdraw(amount);
            receiver.deposit(amount);
            System.out.println("Transfer Successful!");
            sender.printTransactions();
            receiver.printTransactions();
        } else {
            System.out.println("Transfer Failed!");
        }
    }

    public void showAccounts() {
        System.out.println("\n--- All Accounts ---");
        for (Account acc : accounts.values()) {
            System.out.println("Acc No: " + acc.getAccountNumber() + " | Name: " + acc.getName() + " | Balance: " + acc.getBalance());
        }
    }
}
