package service;

import dao.*;
import model.*;
import java.util.*;

public class BankService {

 private UserDAO userDAO=new UserDAO();
 private TransactionDAO txnDAO=new TransactionDAO();

 public boolean register(int acc,String pass){

  User u=new User();
  u.setAccountNo(acc);
  u.setPassword(pass);

  return userDAO.register(u);
 }

 public User login(int acc,String pass){
  return userDAO.login(acc,pass);
 }
 
 public double checkBalance(int acc){

	    User u = userDAO.getUser(acc);

	    if(u != null){
	        return u.getBalance();
	    }

	    return 0;
	}


 public boolean deposit(int acc,double amt){

  User u=userDAO.getUser(acc);
  if(u==null) return false;

  double newBal=u.getBalance()+amt;

  userDAO.updateBalance(acc,newBal);

  Transaction t=new Transaction();
  t.setFromAcc(acc);
  t.setToAcc(acc);
  t.setAmount(amt);
  t.setType("DEPOSIT");

  txnDAO.add(t);

  return true;
 }

 public boolean transfer(int from,int to,double amt){

  User s=userDAO.getUser(from);
  User r=userDAO.getUser(to);

  if(s==null||r==null) return false;
  if(s.getBalance()<amt) return false;

  userDAO.updateBalance(from,s.getBalance()-amt);
  userDAO.updateBalance(to,r.getBalance()+amt);

  Transaction t=new Transaction();
  t.setFromAcc(from);
  t.setToAcc(to);
  t.setAmount(amt);
  t.setType("TRANSFER");

  txnDAO.add(t);

  return true;
 }

 public List<Transaction> history(int acc){
  return txnDAO.history(acc);
 }
}
