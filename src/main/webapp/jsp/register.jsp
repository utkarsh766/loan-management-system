<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register - Loan Management System</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/register.css">
</head>
<body>

<div class="container">
    <div class="row justify-content-center">
        <div class="col-md-5">

            <div class="card p-4 shadow">
                <h3 class="text-center mb-3">User Registration</h3>

                <%
                    String success = request.getParameter("success");
                    if ("1".equals(success)) {
                %>
                    <div class="alert alert-success text-center">
                        Registration Successful! Please Login.
                    </div>
                <%
                    }

                    String error = request.getParameter("error");
                    if ("exists".equals(error)) {
                %>
                    <div class="alert alert-danger text-center">
                        Email already registered!
                    </div>
                <%
                    } else if ("server".equals(error)) {
                %>
                    <div class="alert alert-danger text-center">
                        Server error! Try again later.
                    </div>
                <%
                    } else if ("invalid".equals(error)) {
                %>
                    <div class="alert alert-warning text-center">
                        Invalid input! Please check your details.
                    </div>
                <%
                    }
                %>

                <form action="<%= request.getContextPath() %>/RegisterServlet" method="post">

                    <div class="mb-3">
                        <label class="form-label">Full Name</label>
                        <input type="text" name="name" class="form-control" placeholder="Enter full name" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Email</label>
                        <input type="email" name="email" class="form-control" placeholder="Enter email" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Password</label>
                        <input type="password" name="password" class="form-control" placeholder="Enter password" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Age</label>
                        <input type="number" name="age" class="form-control" min="18" placeholder="Minimum 18" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Salary</label>
                        <input type="number" name="salary" class="form-control" step="0.01" placeholder="Enter salary" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Credit Score</label>
                        <input type="number" name="creditScore" class="form-control" min="300" max="900" placeholder="300 - 900" required>
                    </div>

                    <div class="d-grid">
                        <button type="submit" class="btn btn-success">Register</button>
                    </div>

                </form>

                <hr>

                <div class="text-center">
                    <a href="<%= request.getContextPath() %>/jsp/login.jsp">
                        Already have an account? Login
                    </a>
                </div>

                <div class="text-center mt-2">
                    <a href="<%= request.getContextPath() %>/index.jsp">
                        Back to Home
                    </a>
                </div>

            </div>

        </div>
    </div>
</div>

</body>
</html>