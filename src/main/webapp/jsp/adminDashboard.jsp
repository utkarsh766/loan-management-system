<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    // Prevent browser caching
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1
    response.setHeader("Pragma", "no-cache"); // HTTP 1.0
    response.setDateHeader("Expires", 0); // Proxies
%>

<%
    // Check for valid session
    session = request.getSession(false);
    if (session == null || !"ADMIN".equals(session.getAttribute("role"))) {
        response.sendRedirect(request.getContextPath() + "/jsp/adminLogin.jsp");
        return;
    }
%>
<%@ page import="java.util.List" %>
<%@ page import="com.lms.model.LoanApplication" %>
<%@ page import="com.lms.dao.AdminDAO" %>

<%
    String role = (String) session.getAttribute("role");

    if (role == null || !"ADMIN".equalsIgnoreCase(role)) {
        response.sendRedirect(request.getContextPath() + "/jsp/adminLogin.jsp");
        return;
    }
    List<LoanApplication> pendingLoans = AdminDAO.getPendingLoans();
%>

<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard - LMS</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="../css/adminDashboard.css">
</head>
<body>

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container-fluid">
        <a class="navbar-brand" href="#">LMS Admin</a>
        <div class="d-flex">
            <form action="<%= request.getContextPath() %>/LogoutServlet" method="post">
                <button type="submit" class="btn btn-danger btn-sm">Logout</button>
            </form>
        </div>
    </div>
</nav>

<div class="container mt-4 card-container">

    <h3>Pending Loan Applications</h3>

    <!-- Feedback Messages -->
    <%
        String msg = request.getParameter("msg");
        if ("approved".equals(msg)) {
    %>
        <div class="alert alert-success">Loan Approved Successfully</div>
    <%
        } else if ("rejected".equals(msg)) {
    %>
        <div class="alert alert-warning">Loan Rejected</div>
    <%
        } else if ("error".equals(msg)) {
    %>
        <div class="alert alert-danger">Action Failed!</div>
    <%
        }
    %>

    <div class="table-responsive">
        <table class="table table-striped table-bordered align-middle">
            <thead class="table-dark">
                <tr>
                    <th>Application ID</th>
                    <th>User ID</th>
                    <th>Amount</th>
                    <th>Credit Score</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
            <%
                if (pendingLoans != null && !pendingLoans.isEmpty()) {
                    for (LoanApplication loan : pendingLoans) {
            %>
                <tr>
                    <td><%= loan.getApplicationId() %></td>
                    <td><%= loan.getUserId() %></td>
                    <td>₹<%= String.format("%.2f", loan.getLoanAmount()) %></td>
                    <td><%= loan.getCreditScore() %></td>
                    <td>
                        <form action="<%= request.getContextPath() %>/LoanApproveServlet" method="post" style="display:inline;">
                            <input type="hidden" name="applicationId" value="<%= loan.getApplicationId() %>"/>
                            <button class="btn btn-success btn-sm">Approve</button>
                        </form>
                        <form action="<%= request.getContextPath() %>/LoanRejectServlet" method="post" style="display:inline;">
                            <input type="hidden" name="applicationId" value="<%= loan.getApplicationId() %>"/>
                            <button class="btn btn-danger btn-sm">Reject</button>
                        </form>
                    </td>
                </tr>
            <%
                    }
                } else {
            %>
                <tr>
                    <td colspan="5" class="text-center">No pending applications</td>
                </tr>
            <%
                }
            %>
            </tbody>
        </table>
    </div>

</div>

</body>
</html>