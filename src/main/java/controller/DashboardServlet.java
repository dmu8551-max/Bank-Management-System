package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import service.BankService;
import model.User;

import java.io.IOException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

 protected void doGet(HttpServletRequest req, HttpServletResponse res)
 throws ServletException, IOException {

  HttpSession session = req.getSession(false);

  if(session == null || session.getAttribute("user") == null){
   res.sendRedirect("login.jsp");
   return;
  }

  User user = (User) session.getAttribute("user");

  BankService service = new BankService();

  double balance = service.checkBalance(user.getAccountNo());

  req.setAttribute("balance", balance);

  req.getRequestDispatcher("dashboard.jsp").forward(req, res);
 }
}
