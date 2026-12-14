
package com.codomax.bank;

import java.util.ArrayList;
import java.util.Scanner;

public class BankingManagementApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Transaction> transactions = new ArrayList<>();

        // Create bank accounts
        SavingsAccount savings = new SavingsAccount(
                101, "Madhuri", 10000, 2000);

        CurrentAccount current = new CurrentAccount(
                102, "Madhuri", 5000, 3000);

        BankAccount account = savings;

        int choice;

        do {
            System.out.println("\n===== BANKING MANAGEMENT SYSTEM =====");
            System.out.println("1. Select Savings Account");
            System.out.println("2. Select Current Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Check Balance");
            System.out.println("6. Display Account Details");
            System.out.println("7. View Transaction History");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    account = savings;
                    System.out.println("Savings Account Selected");
                    break;

                case 2:
                    account = current;
                    System.out.println("Current Account Selected");
                    break;

                case 3:
                    System.out.print("Enter deposit amount: ");
                    double deposit = sc.nextDouble();

                    double oldBalance = account.getBalance();
                    account.deposit(deposit);

                    if (deposit > 0) {
                        transactions.add(
                                new Transaction("DEPOSIT", deposit));
                    }
                    break;

                case 4:
                    System.out.print("Enter withdrawal amount: ");
                    double withdraw = sc.nextDouble();

                    double previousBalance = account.getBalance();
                    account.withdraw(withdraw);

                    if (withdraw > 0 &&
                            account.getBalance() < previousBalance) {
                        transactions.add(
                                new Transaction("WITHDRAWAL", withdraw));
                    }
                    break;

                case 5:
                    account.checkBalance();
                    break;

                case 6:
                    account.displayDetails();
                    break;

                case 7:
                    System.out.println("\n===== TRANSACTION HISTORY =====");

                    if (transactions.isEmpty()) {
                        System.out.println("No transactions available.");
                    } else {
                        for (Transaction t : transactions) {
                            t.displayTransaction();
                        }
                    }
                    break;

                case 8:
                    System.out.println("Thank you for using our bank!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}
