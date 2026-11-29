<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.lms.model.LoanAccount, com.lms.dao.LoanStatusDAO" %>

<%
    // Session check
    if (session == null || session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
        return;
    }

    int userId = (Integer) session.getAttribute("userId");
    List<LoanAccount> loans = LoanStatusDAO.getLoanStatus(userId);
%>

<!DOCTYPE html>
<html>
<head>
    <title>Loan Status - LMS</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body>

<div class="container mt-4">
    <h3>Your Loan Status</h3>

    <table class="table table-striped mt-3">
        <thead class="table-dark">
        <tr>
            <th>Account ID</th>
            <th>Application ID</th>
            <th>Approved Amount</th>
            <th>Remaining Amount</th>
            <th>EMI Amount</th>
        </tr>
        </thead>

        <tbody>
        <%
            if (loans != null && !loans.isEmpty()) {
                for (LoanAccount loan : loans) {
        %>
        <tr>
            <td><%= loan.getAccountId() %></td>
            <td><%= loan.getApplicationId() %></td>
            <td>₹<%= loan.getApprovedAmount() %></td>
            <td>₹<%= loan.getRemainingAmount() %></td>
            <td>₹<%= loan.getEmiAmount() %></td>
        </tr>
        <%
                }
            } else {
        %>
        <tr>
            <td colspan="5" class="text-center">No loans found</td>
        </tr>
        <%
            }
        %>
        </tbody>

    </table>
</div>

</body>
</html>