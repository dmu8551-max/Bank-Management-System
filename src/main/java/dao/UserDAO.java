package dao;

import util.DBConnection;
import model.User;
import java.sql.*;

public class UserDAO {

 public boolean register(User u){

  try{
   Connection con=DBConnection.getConnection();

   String sql="INSERT INTO users(accountNo,password,balance) VALUES(?,?,0)";

   PreparedStatement ps=con.prepareStatement(sql);
   ps.setInt(1,u.getAccountNo());
   ps.setString(2,u.getPassword());

   return ps.executeUpdate()>0;
  }
  catch(Exception e){ e.printStackTrace(); }

  return false;
 }

 public User login(int acc,String pass){

  try{
   Connection con=DBConnection.getConnection();

   String sql="SELECT * FROM users WHERE accountNo=? AND password=?";

   PreparedStatement ps=con.prepareStatement(sql);
   ps.setInt(1,acc);
   ps.setString(2,pass);

   ResultSet rs=ps.executeQuery();

   if(rs.next()){

    User u=new User();
    u.setAccountNo(rs.getInt("accountNo"));
    u.setBalance(rs.getDouble("balance"));

    return u;
   }
  }
  catch(Exception e){ e.printStackTrace(); }

  return null;
 }

 public boolean updateBalance(int acc,double bal){

  try{
   Connection con=DBConnection.getConnection();

   String sql="UPDATE users SET balance=? WHERE accountNo=?";

   PreparedStatement ps=con.prepareStatement(sql);
   ps.setDouble(1,bal);
   ps.setInt(2,acc);

   return ps.executeUpdate()>0;
  }
  catch(Exception e){ e.printStackTrace(); }

  return false;
 }

 public User getUser(int acc){

  try{
   Connection con=DBConnection.getConnection();

   String sql="SELECT * FROM users WHERE accountNo=?";

   PreparedStatement ps=con.prepareStatement(sql);
   ps.setInt(1,acc);

   ResultSet rs=ps.executeQuery();

   if(rs.next()){

    User u=new User();
    u.setAccountNo(rs.getInt("accountNo"));
    u.setBalance(rs.getDouble("balance"));
    u.setPassword(rs.getString("password"));

    return u;
   }
  }
  catch(Exception e){ e.printStackTrace(); }

  return null;
 }
}

