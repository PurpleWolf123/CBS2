import java.util.Scanner;

class BankAccount {
    private String accountHolder;
    private String accountNumber;
    private double balance;

    public BankAccount(String accountHolder, String accountNumber) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = 0.0;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("✅ Deposit successful. New balance: $" + balance);
        } else {
            System.out.println("❌ Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("✅ Withdrawal successful. New balance: $" + balance);
        } else {
            System.out.println("❌ Insufficient funds or invalid amount.");
        }
    }

    public void checkBalance() {
        System.out.println("💰 Current balance: $" + balance);
    }

    public String getAccountInfo() {
        return "👤 Account Holder: " + accountHolder + "\n🔢 Account Number: " + accountNumber;
    }
}

public class CodingalBank {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("🏦 Welcome to Codingal Bank!");
        System.out.print("Enter account holder name: ");
        String name = scanner.nextLine();

        System.out.print("Enter account number: ");
        String accNumber = scanner.nextLine();

        BankAccount account = new BankAccount(name, accNumber);

        while (true) {
            System.out.println("\n📋 Choose an option:");
            System.out.println("1️⃣ Deposit");
            System.out.println("2️⃣ Withdraw");
            System.out.println("3️⃣ Check Balance");
            System.out.println("4️⃣ Account Info");
            System.out.println("5️⃣ Exit");
            System.out.print("👉 Your choice: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: $");
                    double depositAmount = scanner.nextDouble();
                    account.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("Enter withdrawal amount: $");
                    double withdrawAmount = scanner.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;
                case 3:
                    account.checkBalance();
                    break;
                case 4:
                    System.out.println(account.getAccountInfo());
                    break;
                case 5:
                    System.out.println("👋 Thank you for banking with Codingal Bank!");
                    scanner.close();
                    return;
                default:
                    System.out.println("⚠️ Invalid choice. Please try again.");
            }
        }
    }
}
