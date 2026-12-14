
package com.codomax.bank;

public class SavingsAccount extends BankAccount {

    private double minimumBalance;

    // Constructor
    public SavingsAccount(int accountNumber, String accountHolder,
                          double balance, double minimumBalance) {

        super(accountNumber, accountHolder, balance);
        this.minimumBalance = minimumBalance;
    }

    // Getter
    public double getMinimumBalance() {
        return minimumBalance;
    }

    // Method overriding
    @Override
    public void withdraw(double amount) {

        if (amount > 0 && getBalance() - amount >= minimumBalance) {

            super.withdraw(amount);

        } else {
            System.out.println("Minimum balance requirement not maintained.");
        }
    }
}
