
package com.codomax.bank;

public class CurrentAccount extends BankAccount {

    private double overdraftLimit;

    // Constructor
    public CurrentAccount(int accountNumber, String accountHolder,
                          double balance, double overdraftLimit) {

        super(accountNumber, accountHolder, balance);
        this.overdraftLimit = overdraftLimit;
    }

    // Getter
    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    // Method overriding
    @Override
    public void withdraw(double amount) {

        if (amount > 0 && amount <= getBalance() + overdraftLimit) {

            double currentBalance = getBalance();

            if (amount <= currentBalance) {
                super.withdraw(amount);
            } else {
                double remaining = amount - currentBalance;
                super.withdraw(currentBalance);

                System.out.println("Overdraft used: " + remaining);
            }

        } else {
            System.out.println("Overdraft limit exceeded.");
        }
    }
}
