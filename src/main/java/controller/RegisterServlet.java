package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import model.User;
import service.BankService;
import dao.UserDAO;
import java.io.IOException;


@WebServlet("/register")
public class RegisterServlet extends HttpServlet{

 protected void doPost(HttpServletRequest req,HttpServletResponse res)
 throws IOException,ServletException{

  int acc=Integer.parseInt(req.getParameter("acc"));
  String pass=req.getParameter("pass");
  String cpass=req.getParameter("cpass");

  if(!pass.equals(cpass)){
   req.setAttribute("error","Password mismatch");
   req.getRequestDispatcher("register.jsp").forward(req,res);
   return;
  }

  User u=new User();
  u.setAccountNo(acc);
  u.setPassword(pass);
 
  if(new UserDAO().register(u))
   res.sendRedirect("login.jsp");
  else
   res.sendRedirect("register.jsp");
 }
}

