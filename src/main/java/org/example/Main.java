package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Bank bank = new Bank();
        Account currentUser = bank.findAccount("ABC1234");

        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        while (isRunning){
            System.out.println("### WELCOME TO YOUR BANKING APP ###");
            System.out.println("WHAT ARE YOU PLANNING TO DO TODAY? \n Choose from the list below.");
            System.out.println(" 1. WITHDRAW \n 2. DEPOSIT \n 3. TRANSFER \n 4. TRANSACTION HISTORY " +
                    "\n 5. VIEW BALANCE \n 6. ALL ACCOUNTS INFO \n 7. ADD ACCOUNT \n 8. EXIT");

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
                    System.out.println();
                    break;

                case 2:
                    System.out.print("Enter amount to deposit R");
                    double amountToDeposit = scanner.nextDouble();
                    currentUser.deposit(amountToDeposit);
                    System.out.println();
                    break;

                case 3:
                    System.out.print("Enter Account number to transfer to: ");
                    String accountNumber = scanner.next();
                    System.out.print("Enter amount to transfer: R");
                    double amountTransfer = scanner.nextDouble();
                    bank.transfer(currentUser, accountNumber, amountTransfer);
                    System.out.println();
                    break;

                case 4:
                    System.out.println("***** TRANSACTION HISTORY *****");
                    currentUser.getTransactionHistory();
                    System.out.println();
                    break;

                case 5:
                    currentUser.showBalance();
                    System.out.println();
                    break;

                case 6:
                    bank.viewAllAccountsInformation();
                    System.out.println();
                    break;

                case 7:
                    System.out.print("Enter AccountHolder name: ");
                    String accountHolder = scanner.next();
                    System.out.print("Enter account number: ");
                    String accountNum = scanner.next();
                    System.out.print("Enter the initial bank deposit: R");
                    double initialDeposit = scanner.nextDouble();
                    bank.addAccount(new Account(accountHolder, accountNum, initialDeposit));
                    System.out.println();
                    break;

                case 8:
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