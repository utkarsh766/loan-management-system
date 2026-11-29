<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);

    if (session != null 
        && session.getAttribute("userId") != null 
        && "ADMIN".equalsIgnoreCase((String) session.getAttribute("role"))) {
        response.sendRedirect(request.getContextPath() + "/jsp/adminDashboard.jsp");
        return;
    }
%>

<!-- ADMIN LOGIN HTML ONLY -->
<!DOCTYPE html>
<html>
<head>
    <title>Admin Login - Loan Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/adminLogin.css">
</head>
<body>

<div class="container">
    <div class="row justify-content-center">
        <div class="col-md-4">

            <div class="card p-4 shadow">
                <h3 class="text-center mb-3">Admin Login</h3>

                <!-- Error Message -->
                <%
                    String error = request.getParameter("error");
                    if ("invalid".equals(error)) {
                %>
                    <div class="alert alert-danger text-center">
                        Invalid Admin Email or Password
                    </div>
                <%
                    }
                %>

                <!-- Admin Login Form -->
                <form action="<%= request.getContextPath() %>/AdminLoginServlet" method="post">
                    <div class="mb-3">
                        <label for="email" class="form-label">Email</label>
                        <input type="email" name="email" id="email" class="form-control" placeholder="Enter admin email" required>
                    </div>

                    <div class="mb-3">
                        <label for="password" class="form-label">Password</label>
                        <input type="password" name="password" id="password" class="form-control" placeholder="Enter password" required>
                    </div>

                    <div class="d-grid">
                        <button type="submit" class="btn btn-primary">Login</button>
                    </div>
                </form>

                <hr>
                <div class="text-center">
                    <a href="<%= request.getContextPath() %>/index.jsp">Back to Home</a>
                </div>

            </div>
        </div>
    </div>
</div>

</body>
</html>