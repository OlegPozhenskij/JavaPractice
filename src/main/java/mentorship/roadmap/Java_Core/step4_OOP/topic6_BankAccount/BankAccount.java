package mentorship.roadmap.Java_Core.step4_OOP.topic6_BankAccount;

public class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        System.out.println("Пополнение на: " + amount + "$");
        balance += amount;
    }

    public void withdraw(double amount) {
        if (getBalance() < amount) System.out.println("Недостаточно средств для вывода!");
        else {
            System.out.println("Вывод на: " + amount + "$");
            balance -= amount;
        }
    }

    public double getBalance() {
        return balance;
    }
}
