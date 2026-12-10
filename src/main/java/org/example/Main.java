package org.example;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Account account1 = new Account("Cally", "ABC1234", 2300);
        Account account2 = new Account("Vision", "XYZ3321", 0);
        Account account3 = new Account("C K", "AAA1224", 20);
        Account currentUser = account1;

        List<Account> allAccounts = new ArrayList<>();
        allAccounts.add(account1);
        allAccounts.add(account2);
        allAccounts.add(account3);
        Bank bank = new Bank(allAccounts);

        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        while (isRunning){
            System.out.println("### WELCOME TO YOUR BANKING APP ###");
            System.out.println("WHAT ARE YOU PLANNING TO DO TODAY? \n Choose from the list below.");
            System.out.println(" 1. WITHDRAW \n 2. DEPOSIT \n 3. TRANSFER \n 4. TRANSACTION HISTORY " +
                    "\n 5. VIEW BALANCE \n 6. ALL ACCOUNTS INFO \n 7. EXIT");

            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            }catch (InputMismatchException e){
                System.out.println("Please enter a valid option");
                scanner.nextLine();
                continue;
            }

            switch (choice){
                case 1:
                    System.out.print("Amount to withdraw R");
                    double amount = scanner.nextDouble();
                    currentUser.withdraw(amount);
                    Logger.log(Logger.Level.INFO, "withdrawn R" + amount );
                    break;

                case 2:
                    System.out.print("Enter amount to deposit R");
                    double amountToDeposit = scanner.nextDouble();
                    currentUser.deposit(amountToDeposit);
                    break;

                case 3:
                    System.out.print("Enter Account number to transfer to");
                    String accountNumber = scanner.next();
                    System.out.print("Enter amount to transfer");
                    double amountTransfer = scanner.nextDouble();
                    bank.transfer(currentUser, accountNumber, amountTransfer);
                    break;

                case 4:
                    System.out.println("***** TRANSACTION HISTORY *****");
                    currentUser.getTransactionHistory();
                    break;

                case 5:
                    currentUser.showBalance();
                    break;

                case 6:
                    bank.viewAllAccountsInformation();
                    break;

                case 7:
                    isRunning = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Please, Enter a valid number on the given list.");
            }
        }
        scanner.close();
    }
}