<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.lms.model.LoanAccount, com.lms.dao.LoanStatusDAO" %>

<%
    session = request.getSession(false);

    if (session == null || session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
        return;
    }

    int userId = Integer.parseInt(session.getAttribute("userId").toString());

    List<LoanAccount> loans = LoanStatusDAO.getLoanStatus(userId);
%>

<!DOCTYPE html>
<html>
<head>
    <title>Pay EMI</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body>

<div class="container mt-4">

    <h3>Pay EMI</h3>

    <%
        if (loans == null || loans.isEmpty()) {
    %>
        <div class="alert alert-warning">No active loans found.</div>
    <%
        } else {
    %>

    <form action="<%= request.getContextPath() %>/EmiPaymentServlet" method="post">

        <div class="mb-3">
            <label>Select Loan Account</label>

            <select name="accountId" class="form-select" required>
                <option value="">-- Select Loan --</option>

                <%
                    for (LoanAccount loan : loans) {
                        if (loan.getRemainingAmount() > 0) {
                %>

                <option value="<%= loan.getAccountId() %>">
                    Account ID: <%= loan.getAccountId() %>
                    | Remaining: ₹<%= String.format("%.2f", loan.getRemainingAmount()) %>

					| EMI: ₹<%= String.format("%.2f", loan.getEmiAmount()) %>               </option>

                <%
                        }
                    }
                %>

            </select>
        </div>

        <button type="submit" class="btn btn-primary">Pay EMI</button>
    </form>

    <%
        }
    %>

    <br>
    <a href="<%= request.getContextPath() %>/jsp/userDashboard.jsp" class="btn btn-secondary">
        Back to Dashboard
    </a>

</div>

</body>
</html>