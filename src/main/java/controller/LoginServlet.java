package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import model.User;
import service.BankService;
import dao.UserDAO;
import java.io.IOException;

	
	@WebServlet("/login")
	public class LoginServlet extends HttpServlet{

	 protected void doPost(HttpServletRequest req,HttpServletResponse res)
	 throws IOException{

	  int acc=Integer.parseInt(req.getParameter("acc"));
	  String pass=req.getParameter("pass");

	  User u=new UserDAO().login(acc,pass);

	  if(u!=null){
	   HttpSession s=req.getSession();
	   s.setAttribute("user",u);
	   res.sendRedirect("dashboard");
	  }else res.sendRedirect("login.jsp");
	 }
	}


