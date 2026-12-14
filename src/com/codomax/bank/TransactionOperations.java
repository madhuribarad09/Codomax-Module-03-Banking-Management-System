
package com.codomax.bank;

public interface TransactionOperations {

    void deposit(double amount);

    void withdraw(double amount);

    void checkBalance();
}
