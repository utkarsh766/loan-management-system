<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.lms.dao.PaymentDAO, com.lms.model.EmiPayment" %>

<%
    session = request.getSession(false);

    if (session == null || session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
        return;
    }

    int userId = Integer.parseInt(session.getAttribute("userId").toString());

    List<EmiPayment> payments = PaymentDAO.getPaymentHistory(userId);
%>

<!DOCTYPE html>
<html>
<head>
    <title>Payment History</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body>

<div class="container mt-4">

    <h3>EMI Payment History</h3>

    <table class="table table-striped mt-3">

        <thead class="table-dark">
        <tr>
            <th>Payment ID</th>
            <th>Account ID</th>
            <th>EMI Amount</th>
            <th>Date</th>
        </tr>
        </thead>

        <tbody>

        <%
            if (payments != null && !payments.isEmpty()) {
                for (EmiPayment p : payments) {
        %>

        <tr>
            <td><%= p.getPaymentId() %></td>
            <td><%= p.getAccountId() %></td>
			<td>₹<%= String.format("%.2f", p.getEmiAmount()) %></td>
			<td><%= p.getPaymentDate() %></td>
        </tr>

        <%
                }
            } else {
        %>

        <tr>
            <td colspan="4" class="text-center text-danger">
                No payment history found
            </td>
        </tr>

        <%
            }
        %>

        </tbody>

    </table>

    <a href="<%= request.getContextPath() %>/jsp/userDashboard.jsp" class="btn btn-secondary">
        Back
    </a>

</div>

</body>
</html>