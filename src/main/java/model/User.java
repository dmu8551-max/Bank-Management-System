package model;

public class User {

 private int accountNo;
 private String password;
 private double balance;

 public int getAccountNo(){ return accountNo; }
 public void setAccountNo(int accountNo){ this.accountNo=accountNo; }

 public String getPassword(){ return password; }
 public void setPassword(String password){ this.password=password; }

 public double getBalance(){ return balance; }
 public void setBalance(double balance){ this.balance=balance; }
}
