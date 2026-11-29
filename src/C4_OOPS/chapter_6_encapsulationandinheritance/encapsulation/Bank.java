package C4_OOPS.chapter_6_encapsulationandinheritance.encapsulation;

class BankAccount {
    private double balance;
    BankAccount(double balance) {
        this.balance = balance;
    }
    // Getter
    public double getBalance() {
        return balance;
    }
    // Deposit Method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount Deposited: " + amount);
        } else {
            System.out.println("Invalid Deposit Amount");
        }
    }
    // Withdraw Method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Amount Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance or Invalid Amount");
        }
    }
}

public class Bank {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(10000);
        account.deposit(5000);
        account.withdraw(3000);
        System.out.println("Current Balance: " + account.getBalance());
    }
}
