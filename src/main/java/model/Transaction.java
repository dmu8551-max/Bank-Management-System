package model;

import java.sql.Timestamp;

public class Transaction {

 private int fromAcc;
 private int toAcc;
 private double amount;
 private String type;
 private Timestamp date;

 public int getFromAcc(){ return fromAcc; }
 public void setFromAcc(int fromAcc){ this.fromAcc=fromAcc; }

 public int getToAcc(){ return toAcc; }
 public void setToAcc(int toAcc){ this.toAcc=toAcc; }

 public double getAmount(){ return amount; }
 public void setAmount(double amount){ this.amount=amount; }

 public String getType(){ return type; }
 public void setType(String type){ this.type=type; }

 public Timestamp getDate(){ return date; }
 public void setDate(Timestamp date){ this.date=date; }
}
