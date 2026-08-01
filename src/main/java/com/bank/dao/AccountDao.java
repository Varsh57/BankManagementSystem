package com.bank.dao;

import com.bank.model.Account;
import com.bank.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class AccountDao {

    public boolean createAccount(Account account) {
        Transaction transaction = null;
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(account);
            transaction.commit();
            return true;
        }

        catch(Exception e) {
            if(transaction != null) {
                transaction.rollback();
            }
            return  false;
        }
    }

    public static  Account searchAccount(int accountNumber) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Account.class,accountNumber);
        }
        catch (Exception e) {
            e.printStackTrace();
            return  null;
        }
    }

    public void deposit(Account account) {
        Transaction transaction = null;

        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(account);
            transaction.commit();
        }
        catch (Exception e) {
            if(transaction != null ){
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public void withdraw(Account account) {
        Transaction transaction = null;
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(account);
            transaction.commit();
        }
        catch (Exception e) {
            if(transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public void deleteAccount(Account account) {
        Transaction transaction = null;
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.remove(account);
            transaction.commit();
        }
        catch (Exception e) {
            if(transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public void updateAccountHoldername(Account account) {
        Transaction transaction = null;
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(account);
            transaction.commit();
        }
        catch (Exception e) {
            if(transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public void transferMoney(Account fromAccountNumber, Account toAccountNumber) {
        Transaction transaction = null;
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(fromAccountNumber);
            session.merge(toAccountNumber);
            transaction.commit();
        }
        catch (Exception e) {
            if(transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public List<Account> displayAllAccounts(){
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Account",Account.class).list();

        }
        catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
}
