<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.lms.model.User, com.lms.model.Eligibility, com.lms.service.LoanEligibilityService, com.lms.dao.LoanDAO" %>
<%
    // Prevent browser back after logout
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);

    String role = (String) session.getAttribute("role");
    Integer userId = (Integer) session.getAttribute("userId");

    if (role == null || !"USER".equalsIgnoreCase(role) || userId == null) {
        response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
        return;
    }
%>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
        return;
    }

    // Eligibility check
    Eligibility eligibility = LoanEligibilityService.checkEligibility(
            user.getUserId(), user.getAge(), user.getSalary(), user.getCreditScore());

    // Max loan allowed
    double maxLoan = LoanEligibilityService.calculateMaxLoan(user.getSalary(), user.getCreditScore());

    // Already sanctioned loans
    double existingLoan = LoanDAO.getTotalLoanByUser(user.getUserId());

    // Remaining loan
    double remainingLoan = maxLoan - existingLoan;

    String error = request.getParameter("error");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Apply Loan</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<div class="container mt-4">
    <h3>Apply for a Loan</h3>

    <!-- Eligibility Message -->
    <%
        if (!eligibility.isEligible()) {
    %>
        <div class="alert alert-warning">
            You are not eligible: <%= eligibility.getReason() %>
        </div>
    <%
        } else {
    %>
        <div class="alert alert-success">
            You are eligible. Max loan: ₹<%= String.format("%.2f", maxLoan) %> | 
            Remaining loan: ₹<%= String.format("%.2f", remainingLoan) %>
        </div>
    <%
        }
    %>

    <!-- Error Messages -->
    <%
        if ("limitExceeded".equals(error)) {
    %>
        <div class="alert alert-danger mt-2">
            Total loan limit exceeded! Your remaining limit is ₹<%= String.format("%.2f", remainingLoan) %>.
        </div>
    <%
        } else if ("maxAmountExceeded".equals(error)) {
    %>
        <div class="alert alert-danger mt-2">
            Loan amount exceeds your maximum eligible limit.
        </div>
    <%
        } else if ("notEligible".equals(error)) {
    %>
        <div class="alert alert-danger mt-2">
            You are not eligible for a loan.
        </div>
    <%
        } else if ("invalid".equals(error)) {
    %>
        <div class="alert alert-danger mt-2">
            Invalid input. Check loan amount or tenure.
        </div>
    <%
        } else if ("server".equals(error)) {
    %>
        <div class="alert alert-danger mt-2">
            Server error. Try again later.
        </div>
    <%
        }
    %>

    <!-- Loan Form -->
    <form action="<%= request.getContextPath() %>/LoanApplyServlet" method="post" class="mt-3">
        <div class="mb-3">
            <label>Loan Type</label>
            <select name="loanType" class="form-select" <%= !eligibility.isEligible() ? "disabled" : "" %> required>
                <option value="">Select Loan Type</option>
                <option value="Home Loan">Home Loan</option>
                <option value="Personal Loan">Personal Loan</option>
                <option value="Car Loan">Car Loan</option>
                <option value="Education Loan">Education Loan</option>
            </select>
        </div>

        <div class="mb-3">
            <label>Loan Amount</label>
            <input type="number" name="amount" class="form-control"
                   step="0.01" min="1000" max="<%= remainingLoan %>"
                   <%= !eligibility.isEligible() ? "disabled" : "" %> required>
            <% if (eligibility.isEligible()) { %>
                <small class="text-muted">
                    Max remaining: ₹<%= String.format("%.2f", remainingLoan) %>
                </small>
            <% } %>
        </div>

        <div class="mb-3">
            <label>Tenure (months)</label>
            <input type="number" name="tenure" class="form-control" min="1"
                   <%= !eligibility.isEligible() ? "disabled" : "" %> required>
        </div>

        <div class="d-grid">
            <button type="submit" class="btn btn-primary" <%= !eligibility.isEligible() ? "disabled" : "" %>>
                Apply
            </button>
        </div>
        <div class="d-grid gap-2 mt-2">
    <a href="<%= request.getContextPath() %>/jsp/userDashboard.jsp" class="btn btn-secondary">
        Back to Dashboard
    </a>
		</div>
    </form>
</div>

</body>
</html>