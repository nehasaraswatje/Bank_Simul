// Bank Account Simulation
// Task 5: By Student

import java.util.*;

class Account {
    String name;
    double accNo;
    double balance;
    ArrayList<String> transactionHistory = new ArrayList();

    // Constructor
    Account(String name, int accNo, double balance) {
        this.name = name;
        this.accNo = accNo;
        this.balance = balance;
        transactionHistory.add("Account created with balance: " + balance);
    }

    // Deposit Method
    void deposit(double amount) {
        if(amount > 0) {
            balance += amount;
            transactionHistory.add("Deposited: " + amount + " | Balance: " + balance);
            System.out.println(amount + " deposited successfully!");
        } else {
            System.out.println("Deposit amount should be greater than 0");
        }
    }

    // Withdraw Method
    void withdraw(double amount) {
        if(amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdrawn: " + amount + " | Balance: " + balance);
            System.out.println(amount + " withdrawn successfully!");
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    // Check Balance
    void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    // Show Transaction History
    void showHistory() {
        System.out.println("Transaction History:");
        for(String record : transactionHistory) {
            System.out.println(record);
        }
    }
}

public class BankAccount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Account creation
        System.out.print("Enter your Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        double accNo = sc.nextInt();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        Account acc = new Account(name, (int) accNo, balance);

        int choice;
        do {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double dep = sc.nextDouble();
                    acc.deposit(dep);
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double wit = sc.nextDouble();
                    acc.withdraw(wit);
                    break;

                case 3:
                    acc.checkBalance();
                    break;

                case 4:
                    acc.showHistory();
                    break;

                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while(choice != 5);

        sc.close();
    }
}
