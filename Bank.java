import java.util.Scanner;

public class Bank {

    private int accountNo;
    private String name;
    private double balance;

    // Create account
    public void createAccount() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        accountNo = sc.nextInt();

        sc.nextLine(); // consume newline
        System.out.print("Enter Account Holder Name: ");
        name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        balance = sc.nextDouble();

        System.out.println("Account created successfully!\n");
    }

    // Deposit money
    public void deposit() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();

        balance += amount;
        System.out.println("Amount deposited successfully.\n");
    }

    // Withdraw money
    public void withdraw() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();

        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful.\n");
        } else {
            System.out.println("Insufficient balance!\n");
        }
    }

    // Display details
    public void display() {
        System.out.println("Account Number : " + accountNo);
        System.out.println("Account Holder : " + name);
        System.out.println("Balance        : " + balance);
    }
}
