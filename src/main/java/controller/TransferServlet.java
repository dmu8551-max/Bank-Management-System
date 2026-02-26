package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import service.BankService;
import model.User;

import java.io.IOException;

@WebServlet("/transfer")
public class TransferServlet extends HttpServlet {

 protected void doPost(HttpServletRequest req, HttpServletResponse res)
 throws ServletException, IOException {

  try {

   HttpSession session = req.getSession(false);

   if(session == null || session.getAttribute("user") == null){
    res.sendRedirect("login.jsp");
    return;
   }

   User user = (User) session.getAttribute("user");

   int toAcc = Integer.parseInt(req.getParameter("toAcc"));
   double amount = Double.parseDouble(req.getParameter("amount"));

   BankService service = new BankService();
   boolean status = service.transfer(user.getAccountNo(), toAcc, amount);

   if(status){

    user.setBalance(user.getBalance() - amount);
    session.setAttribute("user", user);

    res.sendRedirect("dashboard");
   }


  } catch(Exception e){
   e.printStackTrace();
  }
 }
}
