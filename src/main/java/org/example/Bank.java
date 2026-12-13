package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Bank {

    private List<Account> accounts;
    private List<Transactions> transactions;

    public Bank(){
        this.accounts = AccountSaver.loadAccounts();
        this.transactions = new ArrayList<>();
    }

    public void addAccount(Account account){
        accounts.add(account);
        AccountSaver.saveAccounts(accounts);
    }

    public Account findAccount(String accountNumber){
        for (Account targetAccount : accounts){
            if(Objects.equals(targetAccount.getAccountNumber(), accountNumber))
                return targetAccount;
        }
        return null;
    }

    public void transfer(Account from, String receiverNumber, double amount){
        if(receiverNumber == null){
            System.out.println("Invalid account");
            Logger.log(Logger.Level.ERROR, "No account provided");
            return;
        }
        Account receiver = findAccount(receiverNumber);

        if (receiver == null){
            System.out.println("Receiver account does not exist");
            Logger.log(Logger.Level.ERROR, "Transfer failed: receiver not found");
            return;
        }

        if(amount > from.getBalance()){
            System.out.println("Insufficient balance");
            Logger.log(Logger.Level.ERROR, "Transferring more than balance");
            return;
        }
        if(amount <= 0){
            System.out.println("Invalid Amount");
            Logger.log(Logger.Level.ERROR, "Transferring negative amount");
            return;
        }

        from.withdraw(amount);
        //findAccount(receiverNumber).deposit(amount);
        receiver.deposit(amount);
        //AccountSaver.saveAccounts(accounts);
        Logger.log(Logger.Level.INFO,  from.getAccountNumber() + " transferred R" + amount + " TO " + receiverNumber);
        System.out.println();
        System.out.println("Transfer successful");
        transactions.add(new Transactions(TransactionType.TRANSFER_IN, amount));
    }

    public void viewAllAccountsInformation(){
        System.out.println("**** ALL ACCOUNTS INFORMATION ****");
        for(Account account : accounts){
            System.out.println(account);
        }
    }
}
