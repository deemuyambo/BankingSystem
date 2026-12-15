package org.example;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Account {
    private String accountNumber;
    private String accountHolder;
    private double balance;
    private Date dateCreated;
    private List <Transactions> transactions;


    public Account(String accountHolder, String accountNumber, double balance){
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.dateCreated = new Date();
        this.transactions = new ArrayList<>();
    }

    public Account(String accountHolder, String accountNumber, double balance, Date dateCreated){
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.dateCreated = dateCreated;
        this.transactions = new ArrayList<>();
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }
    public Date getDateCreated(){
        return dateCreated;
    }

    public void withdraw(double amount){
        if(amount < 1 ){
            System.out.println("Invalid amount, its negative");
            Logger.log(Logger.Level.ERROR,
                    "Wanted to withdraw negative amount");
            return;
        }
        if (amount > balance){
            System.out.println("Insufficient balance");
            Logger.log(Logger.Level.ERROR, "Wanted to withdraw more than available balance");
            return;
        }
        this.balance -= amount;
        transactions.add(new Transactions(TransactionType.WITHDRAW,amount));
        TransactionSaver.saveTransactions(transactions);
    }

    public void deposit(double amount){
        if(amount < 1 ){
            System.out.println("Invalid amount");
            Logger.log(Logger.Level.ERROR, "wanted to deposit negative amount");
            return;
        }
        this.balance += amount;
        //AccountSaver.saveAccounts();
        transactions.add(new Transactions(TransactionType.DEPOSIT, amount));
        TransactionSaver.saveTransactions(transactions);

    }

    public void getTransactionHistory(){
        for( Transactions transaction: transactions){
            if (transactions.isEmpty()){
                System.out.println("No transactions recorded yet.");
            }
            System.out.println(transaction);
        }
    }

    public void showBalance(){
        System.out.println("Your Balance: " + this.getBalance());
    }

    public String toString() {
        return "ACCOUNT [" + accountHolder + "], accountNumber: " + accountNumber +
                ", balance: " + balance +
                ", dateCreated: " + dateCreated;
    }
}
