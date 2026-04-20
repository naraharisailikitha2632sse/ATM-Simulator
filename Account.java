package atm;
import java.util.ArrayList;

public class Account {
    int accountNumber;
    double balance;
    ArrayList<Transaction> transactions;

    Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        transactions = new ArrayList<>();
    }

    void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    void deposit(double amount) {
        balance += amount;
        transactions.add(new Transaction("Deposit", amount));
        System.out.println("Amount Deposited Successfully");
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            transactions.add(new Transaction("Withdraw", amount));
            System.out.println("Amount Withdrawn Successfully");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    void showTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No Transactions Found");
        } else {
            for (Transaction t : transactions) {
                t.display();
            }
        }
    }
}