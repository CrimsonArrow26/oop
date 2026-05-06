import java.util.Scanner;

public class ATM {
    private double balance;
    private String accountHolder;

    ATM(String name, double bal) { accountHolder = name; balance = bal; }

    void checkBalance() {
        System.out.printf("Account Holder : %s%n", accountHolder);
        System.out.printf("Balance        : Rs. %.2f%n", balance);
    }

    void deposit(double amount) {
        try {
            if (amount <= 0) throw new IllegalArgumentException("Deposit must be positive.");
            balance += amount;
            System.out.printf("Rs. %.2f deposited successfully.%n", amount);
        } catch (IllegalArgumentException e) {
            System.out.println("Deposit Error: " + e.getMessage());
        } finally { System.out.println("Deposit operation completed."); }
    }

    void withdraw(double amount) {
        try {
            if (amount <= 0) throw new IllegalArgumentException("Withdrawal must be positive.");
            if (amount > balance)
                throw new ArithmeticException("Insufficient funds. Available: Rs." + balance);
            balance -= amount;
            System.out.printf("Rs. %.2f withdrawn successfully.%n", amount);
        } catch (IllegalArgumentException e) {
            System.out.println("Input Error: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Transaction Error: " + e.getMessage());
        } finally { System.out.println("Withdrawal operation completed."); }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATM atm = new ATM("Rahul Sharma", 10000.00);
        int choice;

        do {
            System.out.println("\nATM Menu");
            System.out.println("1.Check Balance  2.Deposit  3.Withdraw  4.Exit");
            System.out.print("Enter choice: "); choice = sc.nextInt();

            switch (choice) {
                case 1: atm.checkBalance(); break;
                case 2: System.out.print("Enter deposit amount: ");    atm.deposit(sc.nextDouble());  break;
                case 3: System.out.print("Enter withdrawal amount: "); atm.withdraw(sc.nextDouble()); break;
                case 4: System.out.println("Thank you. Goodbye!"); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 4);
        sc.close();
    }
}
