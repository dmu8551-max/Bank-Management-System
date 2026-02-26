
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.User" %>

<%
User user=(User)session.getAttribute("user");

if(user==null){
 response.sendRedirect("login.jsp");
 return;
}

response.setHeader("Cache-Control","no-cache, no-store, must-revalidate");
response.setHeader("Pragma","no-cache");
response.setDateHeader("Expires", 0);
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head>
<div class="box">

<h2>🏦 KaasuKadai Bank 🌈</h2>

<h3>Account : <%=user.getAccountNo()%></h3>

<h3>Balance : ₹ ${balance}</h3>

<hr>

<div>
<h3>💰 Deposit Money</h3>
<form action="deposit" method="post">
<input type="number" name="amount" placeholder="Enter Amount" required>
<button>Deposit</button>
</form>
</div>

<hr>

<div>
<h3>📤 Transfer Money</h3>
<form action="transfer" method="post">
<input type="number" name="toAcc" placeholder="Receiver Account" required>
<input type="number" name="amount" placeholder="Amount" required>
<button>Send Money</button>
</form>
</div>

<hr>


<a href="logout"><button>🚪 Logout</button></a>

</div>
</body>
</html>
