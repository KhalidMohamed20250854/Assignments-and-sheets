class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount() {
        this.accountNumber = "0000";
        this.balance = 0.0;
    }

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}

public class Problem2 {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("12345", 1000.0);
        acc.deposit(500.0);
        acc.withdraw(300.0);

        System.out.println("Account Number: " + acc.getAccountNumber());
        System.out.println("Final Balance: " + acc.getBalance());
    }
}
