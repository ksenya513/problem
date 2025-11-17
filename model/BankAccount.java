package model;

import exceptions.*;

public class BankAccount {
    private String accountNumber;
    private double balance;
    private String ownerName;
    
    public BankAccount(String accountNumber, double initialBalance, String ownerName) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.ownerName = ownerName;
    }
    
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new InvalidAmountException(amount);
        }
        balance += amount;
    }
    
    public void withdraw(double amount) {
        if (amount <=  0) {// добавляем проверку больше ли баланса(InvalidBalanceMisenought)
            throw new InvalidAmountException(amount);
        }

        if (balance < 0) {
            throw new InsufficientFundsException(balance, amount);
        }
        if (amount > balance) {
            throw new InvalidBalanceMisenought(amount, balance);
        }
        balance -= amount;
    }
    
    public void transfer(BankAccount target, double amount) {
        if (target == null) {
            throw new InvalidAccountException("Целевой счет не существует");
        }
        
        target.deposit(amount);
        this.withdraw(amount);
    }
    
    public void applyInterest(double rate) {
        double interest = balance * rate;
        deposit(interest);// в методе deposit уже прописанно добавление полусенного значения к текущему балансу
    }
    
    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    @Override
    public String toString() {
        return "Счет: " + accountNumber + "\n" + 
            "Владелец: " + ownerName + "\n" + 
            "Баланс: " + balance;
    }
}
