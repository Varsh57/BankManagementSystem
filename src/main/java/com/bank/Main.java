package com.bank;

import com.bank.exception.AccountNotFoundException;
import com.bank.service.BankService;
import com.bank.model.Account;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankService bankService = new BankService();

        Scanner scan = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=============BankManagementSystem==================");
            System.out.println("1.Create Account");
            System.out.println("2.Display all Account");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit");
            System.out.println("5. Withdraw");
            System.out.println("6. Check Balance");
            System.out.println("7. Delete Account");
            System.out.println("8. Update Account Holder Name");
            System.out.println("9. TransferMoney");
            System.out.println("10. Transaction History");
            System.out.println("11. Exit");
            System.out.println("Enter your choice: ");
            choice = scan.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Inside case 1");
                    System.out.println("Enter your AccountNumber: ");
                    int accountNumber = scan.nextInt();

                    System.out.println("Enter your accountHolder name: ");
                    String name =  scan.next();

                    System.out.println("Enter your balance: ");
                    double balance = scan.nextDouble();

                    Account account = new Account( accountNumber,name,balance);
                    bankService.createAccount(account);
                    break;

                case 2:
                    System.out.println("I AM inside case2");
                    bankService.displayAllAccounts();
                    break;

                case 3:
                    System.out.println("Enter your accountNumber: ");
                     accountNumber = scan.nextInt();
                     try{
                    Account account1= bankService.searchAccount(accountNumber);
                    System.out.println(account1);

                    }
                     catch (AccountNotFoundException e) {
                         System.out.println(e.getMessage());
                     }
                    break;

                case 4:
                    System.out.println("Enter your accountNumber: ");
                    accountNumber = scan.nextInt();

                    System.out.println("Enter your deposit amount: ");
                    double deposit = scan.nextDouble();


                    bankService.deposit(accountNumber,deposit);
                    break;

                case 5:
                    System.out.println("Enter your accountNumber: ");
                    accountNumber = scan.nextInt();

                    System.out.println("Enter Withdraw amount: ");
                    double withdraw = scan.nextDouble();

                    bankService.withdrawMoney(accountNumber,withdraw);
                    break;

                case 6:
                    System.out.println("Enter your accountNumber: ");
                    accountNumber = scan.nextInt();

                    bankService.checkBalance(accountNumber);
                    break;

                case 7:
                    System.out.println("Enter your accountNumber: ");
                    accountNumber = scan.nextInt();

                    bankService.deleteAccount(accountNumber);
                    break;

                case 8:
                    System.out.println("Enter your accountNumber: ");
                    accountNumber = scan.nextInt();

                    System.out.println("Enter new account Holder name: ");
                    String updatename = scan.next();

                    bankService.updateAccountHolderName(accountNumber,updatename);
                    break;

                case 9:
                    System.out.println("Enter from AccountNumber: ");
                    int fromAccountNumber = scan.nextInt();

                    System.out.println("Enter to AccountNumber: ");
                    int toAccountNumber = scan.nextInt();

                    System.out.println("Enter the amount");
                    double amount = scan.nextDouble();

                    bankService.transferMoney(fromAccountNumber,toAccountNumber,amount);
                    break;

                case 10:
                    System.out.println("Enter your accountNumber");
                    accountNumber = scan.nextInt();
                    bankService.displayTransactionHistory(accountNumber);
                    break;
                case 11:
                    System.out.println("Thankyou for using BankManagement System");
                    break;


                default:
                    System.out.println("Invalid choice");
            }
        }while (choice != 11);
        scan.close();
    }
}