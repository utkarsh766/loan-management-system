<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.lms.model.LoanApplication" %>
<%@ page import="com.lms.model.LoanAccount" %>
<%@ page import="com.lms.dao.UserDAO" %>
<%@ page import="com.lms.dao.LoanStatusDAO" %>

<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);

    HttpSession sessionObj = request.getSession(false);

    if (sessionObj == null ||
        sessionObj.getAttribute("userId") == null ||
        sessionObj.getAttribute("role") == null ||
        !"USER".equalsIgnoreCase(sessionObj.getAttribute("role").toString())) {

        response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
        return;
    }

    int userId = Integer.parseInt(sessionObj.getAttribute("userId").toString());

    String username = (String) sessionObj.getAttribute("username");

    List<LoanApplication> userLoans = UserDAO.getUserLoans(userId);
    List<LoanAccount> accounts = LoanStatusDAO.getLoanStatus(userId);
%>

<!DOCTYPE html>
<html>
<head>
    <title>User Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body>

<nav class="navbar navbar-dark bg-primary">
    <div class="container-fluid">
        <span class="navbar-brand">LMS Dashboard</span>

        <div class="d-flex align-items-center gap-2">

            <!-- ✅ SAFE USERNAME -->
            <span class="navbar-text text-white me-3">
Welcome, <%= (sessionObj.getAttribute("name") != null ? sessionObj.getAttribute("name") : "User") %>            </span>

            <a href="<%=request.getContextPath()%>/jsp/applyLoan.jsp"
               class="btn btn-success btn-sm">
                Apply Loan
            </a>

            <a href="<%=request.getContextPath()%>/jsp/paymentHistory.jsp"
               class="btn btn-warning btn-sm">
                Payment History
            </a>

            <form action="<%=request.getContextPath()%>/LogoutServlet"
                  method="post" style="display:inline;">
                <button class="btn btn-danger btn-sm">Logout</button>
            </form>
        </div>
    </div>
</nav>

<div class="container mt-4">

<h3>My Loan Applications</h3>

<table class="table table-bordered">
<thead class="table-dark">
<tr>
    <th>ID</th><th>Type</th><th>Amount</th><th>Tenure</th><th>Status</th>
</tr>
</thead>

<tbody>
<% if(userLoans != null && !userLoans.isEmpty()){
    for(LoanApplication l : userLoans){ %>
<tr>
    <td><%=l.getApplicationId()%></td>
    <td><%=l.getLoanType()%></td>
    <td>₹<%=l.getLoanAmount()%></td>
    <td><%=l.getTenure()%></td>
    <td><%=l.getStatus()%></td>
</tr>
<% }} else { %>
<tr><td colspan="5">No Applications</td></tr>
<% } %>
</tbody>
</table>

<hr>

<h3>Active Loans</h3>

<table class="table table-bordered">
<thead class="table-dark">
<tr>
    <th>Acc ID</th><th>App ID</th><th>Approved</th>
    <th>Remaining</th><th>EMI</th><th>Action</th>
</tr>
</thead>

<tbody>
<% if(accounts != null && !accounts.isEmpty()){
    for(LoanAccount a : accounts){ %>
<tr>
    <td><%=a.getAccountId()%></td>
    <td><%=a.getApplicationId()%></td>
    <td>₹<%=a.getApprovedAmount()%></td>
    <td>₹<%= String.format("%.2f", a.getRemainingAmount()) %></td>
<td>₹<%= String.format("%.2f", a.getEmiAmount()) %></td>
    <td>
        <% if(a.getRemainingAmount() > 0){ %>
        <form action="<%=request.getContextPath()%>/jsp/payEmi.jsp" method="post">
            <input type="hidden" name="accountId" value="<%=a.getAccountId()%>"/>
            <button class="btn btn-success btn-sm">Pay EMI</button>
        </form>
        <% } else { %>
        <span class="badge bg-success">Completed</span>
        <% } %>
    </td>
</tr>
<% }} else { %>
<tr><td colspan="6">No Active Loans</td></tr>
<% } %>
</tbody>
</table>

</div>

</body>
</html>