public class BankAccount {
    String accountNumber;
    double balance;

    void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: $" + balance);
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.accountNumber = "123456789";
        account.balance = 2500.75;

        account.displayAccountInfo();
    }
}