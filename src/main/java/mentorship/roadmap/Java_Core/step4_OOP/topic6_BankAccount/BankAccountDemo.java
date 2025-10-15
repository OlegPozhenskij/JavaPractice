package mentorship.roadmap.Java_Core.step4_OOP.topic6_BankAccount;

public class BankAccountDemo {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount("123", 300);
        bankAccount.deposit(700);
        bankAccount.withdraw(20000);
        bankAccount.withdraw(500);
        System.out.println(bankAccount.getBalance());
    }
}
