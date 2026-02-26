package dao;

import util.DBConnection;
import model.Transaction;
import java.sql.*;
import java.util.*;

public class TransactionDAO {

 public boolean add(Transaction t){

  try{
   Connection con=DBConnection.getConnection();

   String sql="INSERT INTO transactions(fromAcc,toAcc,amount,type,date) VALUES(?,?,?,?,NOW())";

   PreparedStatement ps=con.prepareStatement(sql);
   ps.setInt(1,t.getFromAcc());
   ps.setInt(2,t.getToAcc());
   ps.setDouble(3,t.getAmount());
   ps.setString(4,t.getType());

   return ps.executeUpdate()>0;
  }
  catch(Exception e){ e.printStackTrace(); }

  return false;
 }

 public List<Transaction> history(int acc){

  List<Transaction> list=new ArrayList<>();

  try{
   Connection con=DBConnection.getConnection();

   String sql="SELECT * FROM transactions WHERE fromAcc=? OR toAcc=? ORDER BY date DESC";

   PreparedStatement ps=con.prepareStatement(sql);
   ps.setInt(1,acc);
   ps.setInt(2,acc);

   ResultSet rs=ps.executeQuery();

   while(rs.next()){

    Transaction t=new Transaction();
    t.setFromAcc(rs.getInt("fromAcc"));
    t.setToAcc(rs.getInt("toAcc"));
    t.setAmount(rs.getDouble("amount"));
    t.setType(rs.getString("type"));
    t.setDate(rs.getTimestamp("date"));

    list.add(t);
   }
  }
  catch(Exception e){ e.printStackTrace(); }

  return list;
 }
}

