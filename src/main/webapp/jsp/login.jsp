<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);

    if (session != null 
        && session.getAttribute("userId") != null 
        && "USER".equalsIgnoreCase((String) session.getAttribute("role"))) {
        response.sendRedirect(request.getContextPath() + "/jsp/userDashboard.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Login - Loan Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/login.css">
</head>
<body>

<div class="container">
    <div class="row justify-content-center">
        <div class="col-md-4">

            <div class="card p-4 shadow">
                <h3 class="text-center mb-3">Login</h3>

                <%
                    String error = request.getParameter("error");
                    if ("invalid".equals(error)) {
                %>
                    <div class="alert alert-danger text-center">
                        Invalid Email or Password
                    </div>
                <%
                    } else if ("server".equals(error)) {
                %>
                    <div class="alert alert-warning text-center">
                        Server error. Please try again later.
                    </div>
                <%
                    }
                %>

                <!-- Login Form -->
                <form action="<%= request.getContextPath() %>/LoginServlet" method="post">

                    <div class="mb-3">
                        <label for="email" class="form-label">Email</label>
                        <input type="email" id="email" name="email" class="form-control" placeholder="Enter email" required>
                    </div>

                    <div class="mb-3">
                        <label for="password" class="form-label">Password</label>
                        <input type="password" id="password" name="password" class="form-control" placeholder="Enter password" required>
                    </div>

                    <div class="d-grid">
                        <button type="submit" class="btn btn-primary">Login</button>
                    </div>

                </form>

                <hr>

                <div class="text-center">
                    <a href="<%= request.getContextPath() %>/jsp/register.jsp">Create New Account</a>
                </div>

                <div class="text-center mt-2">
                    <a href="<%= request.getContextPath() %>/index.jsp">Back to Home</a>
                </div>

            </div>

        </div>
    </div>
</div>

</body>
</html>