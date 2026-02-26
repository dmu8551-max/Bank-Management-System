package util;

import java.sql.*;

public class DBConnection {

 static String url="jdbc:mysql://localhost:3306/kaasubank";
 static String user="root";
 static String pass="dm123";

 public static Connection getConnection(){

  try{
   Class.forName("com.mysql.cj.jdbc.Driver");
   return DriverManager.getConnection(url,user,pass);
  }
  catch(Exception e){
   e.printStackTrace();
  }

  return null;
 }
}
