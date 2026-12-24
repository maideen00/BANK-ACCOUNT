public class BankDemo {

    public static void main(String[] args) {

        BankAccount account = new BankAccount(5000);

        account.showBalance();

        System.out.println("\n--- Deposit ---");
        account.deposit(2000);

        System.out.println("\n--- Successful Withdrawal ---");
        try {
            account.withdraw(1000);
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n--- Insufficient Funds Case ---");
        try {
            account.withdraw(10000);
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n--- Final Balance ---");
        account.showBalance();

        account.showTransactions();
    }
}
