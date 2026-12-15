package org.example;

import java.util.Date;

public class Transactions {
    private TransactionType transactionType;
    private Date date;
    private double amount;

    public Transactions(TransactionType transactionType, double amount){
        this.transactionType = transactionType;
        this.amount = amount;
        this.date = new Date();
    }

    public Transactions(Date date, TransactionType transactionType, double amount) {
        this.date = new Date();
        this.transactionType = transactionType;
        this.amount = amount;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public Date getDate() {
        return date;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Transactions{" +
                "transactionType: " + transactionType +
                ", date: " + date +
                ", amount: " + amount +
                '}';
    }
}
