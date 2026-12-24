
import java.util.ArrayList;

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

public class BankAccount {

    private double balance;
    private ArrayList<String> transactions;

    public BankAccount(double initialBalance) {
        balance = initialBalance;
        transactions = new ArrayList<>();
        transactions.add("Account opened: Rs." + balance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount!");
            return;
        }

        balance += amount;
        transactions.add("Deposited: Rs." + amount);
        System.out.println("Deposit successful!");
    }

    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return;
        }

        if (amount > balance) {
            throw new InsufficientFundsException(
                "Insufficient funds! Available balance: Rs." + balance
            );
        }

        balance -= amount;
        transactions.add("Withdrawn: Rs." + amount);
        System.out.println("Withdrawal successful!");
    }

    public void showBalance() {
        System.out.printf("Current Balance: Rs.%.2f%n", balance);
    }

    public void showTransactions() {
        System.out.println("\nTransaction History:");

        for (String transaction : transactions) {
            System.out.println(transaction);
        }
    }
}
