package controller;

import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import service.BankService;
import model.User;
 
import java.io.IOException;

@WebServlet("/deposit")
public class DepositServlet extends HttpServlet {

 protected void doPost(HttpServletRequest req, HttpServletResponse res)
 throws ServletException, IOException {

  try {

   HttpSession session = req.getSession(false);

   if(session == null || session.getAttribute("user") == null){
    res.sendRedirect("login.jsp");
    return;
   }

   User user = (User) session.getAttribute("user");

   double amount = Double.parseDouble(req.getParameter("amount"));

   BankService service = new BankService();
   boolean status = service.deposit(user.getAccountNo(), amount);
   if(status){

	   // 🔥 VERY IMPORTANT
	   user.setBalance(user.getBalance() + amount);
	   session.setAttribute("user", user);

	   res.sendRedirect("dashboard");

   }

  } catch(Exception e){
   e.printStackTrace();
  }
 }
}
