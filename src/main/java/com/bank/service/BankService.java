package com.bank.service;


import com.bank.dao.AccountDao;
import com.bank.exception.AccountNotFoundException;
import com.bank.exception.DuplicateAccountException;
import com.bank.exception.InsufficientBalanceException;
import com.bank.exception.InvalidAmountException;
import com.bank.model.Account;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class BankService {

     private HashMap<Integer,Account> accounts = new HashMap<>();
      private AccountDao accountDao = new AccountDao();
    public void createAccount(Account account) {

           if (account.getBalance() < 0) {
               System.out.println("Opening balance can not be negative");
               return;
           }

            boolean isCreated = accountDao.createAccount(account);
            if(isCreated) {
                account.addTransactions("Account created with balance: " + account.getBalance());
                System.out.println("Account created sucessfull");
            }
            else {
                System.out.println("Account already exist");
            }



    }

    public void displayAllAccounts(){
        List<Account> accounts = accountDao.displayAllAccounts();
        for(Account account: accounts) {
            System.out.println(account);
            System.out.println("-----------------------------");
        }

    }

    public Account searchAccount(int accountNumber) throws AccountNotFoundException {

       Account account = AccountDao.searchAccount(accountNumber);
       if(account == null) {
           throw new AccountNotFoundException("Account not found");
       }
       return account;
    }

    public void deposit(int accountNumber, double amount) {
        try {
        Account account = searchAccount(accountNumber);
            if (amount <= 0) {
               throw new InvalidAmountException("Deposite amount must be greater than zero");
            }
                account.setBalance(account.getBalance() + amount);
                accountDao.deposit(account);
                account.addTransactions("Deposited amount: " + amount);
                System.out.println("Amount deposited sucessfull ");

        }
        catch (AccountNotFoundException e) {
            System.out.println(e.getMessage());
        }
        catch(InvalidAmountException e) {
            System.out.println(e.getMessage());
        }
    }

    public void withdrawMoney(int accountNumber, double amount){
        try {
            if(amount <= 0) {
                throw new InvalidAmountException("Amount should be greater than Zero");
            }
            Account account = searchAccount(accountNumber);

            if (account.getBalance() < amount) {
                throw new InsufficientBalanceException("Amount is insufficient to withdraw");
            }
                    account.setBalance(account.getBalance() - amount);
                    accountDao.withdraw(account);
                    account.addTransactions("Withdraw amount: " + amount);
                    System.out.println("Amount withdraw sucessfull");

        }
       catch (AccountNotFoundException e) {
            System.out.println(e.getMessage());
       }

        catch (InvalidAmountException e) {
            System.out.println(e.getMessage());
        }

        catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteAccount(int accountNumber)  {
       try {
           Account account = searchAccount(accountNumber);

           accountDao.deleteAccount(account);
           System.out.println("Account removed sucessfull");

       }
       catch (AccountNotFoundException e) {
           System.out.println(e.getMessage());
       }
    }

    public void checkBalance(int accountNumber) {
        try {
            Account account = searchAccount(accountNumber);

            System.out.println("Available balance: " + account.getBalance());
        }
        catch (AccountNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateAccountHolderName(int accountNumber, String newName) {
        try{
        Account account = searchAccount(accountNumber);

            account.setAccountHolderName(newName );
            accountDao.updateAccountHoldername(account);
            System.out.println("Updated your name Sucessfully");
            System.out.println(account);
        }
      catch (AccountNotFoundException e) {
            System.out.println(e.getMessage());
      }
    }

    public void transferMoney(int fromAccountNumber, int toAccountNumber, double amount) {
       try {
           Account sender = searchAccount(fromAccountNumber);
           Account reciver = searchAccount(toAccountNumber);


           if (fromAccountNumber == toAccountNumber) {
               System.out.println("Sender and reciver can not be same");
               return;
           }

           if (amount <= 0) {
               throw new InvalidAmountException("Amount should be greater than zero");
           }

           if (sender.getBalance() < amount) {
              throw new InsufficientBalanceException("Your amount is Insufficient to transfer");
           }

           sender.setBalance(sender.getBalance() - amount);
           reciver.setBalance(reciver.getBalance() + amount);
           accountDao.transferMoney(sender,reciver);
           sender.addTransactions("Transferred " + amount + " to " + toAccountNumber);
           reciver.addTransactions("Recived " + amount + " from" + fromAccountNumber);
           System.out.println("Amount transferred sucessfull");
       }
       catch (AccountNotFoundException e) {
           System.out.println(e.getMessage());
       }
       catch(InvalidAmountException e) {
           System.out.println(e.getMessage());
       }
       catch (InsufficientBalanceException e) {
           System.out.println(e.getMessage());
       }
    }

    public void displayTransactionHistory(int accountNumber) {
     try {
     Account account = searchAccount(accountNumber);

     System.out.println("Transaction History of " + accountNumber);
     account.displayTransaction();
    }
     catch (AccountNotFoundException e) {
         System.out.println(e.getMessage());
     }
 }
}
