<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>


<%@ page import="java.util.*, model.*" %>

<%
User user = (User)session.getAttribute("user");

if(user == null){
 response.sendRedirect("login.jsp");
 return;
}

/* CACHE BLOCK */
response.setHeader("Cache-Control","no-cache, no-store, must-revalidate");
response.setHeader("Pragma","no-cache");
response.setDateHeader("Expires", 0);

List<Transaction> list = (List<Transaction>)request.getAttribute("transactions");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head>
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">

<div class="box">

<h2>📜 Transaction History</h2>

<table>
<tr>
<th>From</th>
<th>To</th>
<th>Amount</th>
<th>Type</th>
<th>Date</th>
</tr>

<%
if(list != null && !list.isEmpty()){
 for(Transaction t : list){
%>

<tr>
<td><%=t.getFromAcc()%></td>
<td><%=t.getToAcc()%></td>
<td>₹ <%=t.getAmount()%></td>
<td><%=t.getType()%></td>
<td><%=t.getDate()%></td>
</tr>

<%
 }
}else{
%>

<tr>
<td colspan="5">No Transactions Found</td>
</tr>

<%
}
%>

</table>

<br>

<a href="dashboard.jsp">
<button>⬅ Back To Dashboard</button>
</a>

</div>
</body>
</html>
