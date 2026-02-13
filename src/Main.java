import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n=== MINI BANKING SYSTEM ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Show Accounts");
            System.out.println("6. Transaction History");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Account Number: ");
                    int accNo = sc.nextInt();
                    bank.addAccount(new Account(name, accNo, 0));
                    System.out.println("Account created successfully!");
                    break;

                case 2:
                    System.out.print("Account Number: ");
                    int accDeposit = sc.nextInt();
                    System.out.print("Amount to Deposit: ");
                    double amtDeposit = sc.nextDouble();
                    Account dAcc = bank.getAccount(accDeposit);
                    if (dAcc != null) dAcc.deposit(amtDeposit);
                    else System.out.println("Account not found!");
                    break;

                case 3:
                    System.out.print("Account Number: ");
                    int accWithdraw = sc.nextInt();
                    System.out.print("Amount to Withdraw: ");
                    double amtWithdraw = sc.nextDouble();
                    Account wAcc = bank.getAccount(accWithdraw);
                    if (wAcc != null) wAcc.withdraw(amtWithdraw);
                    else System.out.println("Account not found!");
                    break;

                case 4:
                    System.out.print("From Account: ");
                    int from = sc.nextInt();
                    System.out.print("To Account: ");
                    int to = sc.nextInt();
                    System.out.print("Amount to Transfer: ");
                    double amtTransfer = sc.nextDouble();
                    bank.transfer(from, to, amtTransfer);
                    break;

                case 5:
                    bank.showAccounts();
                    break;

                case 6:
                    System.out.print("Enter Account Number for Transaction History: ");
                    int accHist = sc.nextInt();
                    Account histAcc = bank.getAccount(accHist);
                    if (histAcc != null) histAcc.printTransactions();
                    else System.out.println("Account not found!");
                    break;

                case 7:
                    System.out.println("Thank you for using Mini Banking System. Goodbye!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Option! Try again.");
            }
        }
    }
}
