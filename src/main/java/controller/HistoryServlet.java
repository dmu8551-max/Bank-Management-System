package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import model.User;
import model.Transaction;
import service.BankService;

import java.io.IOException;
import java.util.List;

@WebServlet("/History")
public class HistoryServlet extends HttpServlet {

 protected void doGet(HttpServletRequest req, HttpServletResponse res)
 throws ServletException, IOException {

  try {

	  HttpSession session = req.getSession(false);

	  if(session == null || session.getAttribute("user") == null){
	   res.sendRedirect("login.jsp");
	   return;
	  }

	  User user = (User) session.getAttribute("user");

	  BankService service = new BankService();

	  List<Transaction> list =
	          service.history(user.getAccountNo());

	  req.setAttribute("transactions", list);

	  req.getRequestDispatcher("history.jsp").forward(req, res);
	 
  } catch(Exception e){
   e.printStackTrace();
  }
 }
}
