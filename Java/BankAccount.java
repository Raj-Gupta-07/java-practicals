import java.util.Scanner;



public class BankAccountSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter account holder's name: ");
        String name = sc.nextLine();

        System.out.print("Enter withdrawal amount: ₹");
        double amount = sc.nextDouble();

        BankAccount account = new BankAccount();
        account.accountHolder = name;

        try {
            account.withdraw(amount);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
class BankAccount {
    String accountHolder;
    double balance = 10000;

    void withdraw(double amount) {
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        balance = balance - amount;
        System.out.println("Withdrawal successful.");
        System.out.println("Remaining Balance = ₹" + balance);
    }
}
