<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Loan Management System</title>

    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/home.css">
</head>
<body>

    <div class="container">
        <h1>Welcome to Loan Management System</h1>

        <a class="btn" href="<%= request.getContextPath() %>/jsp/login.jsp">User Login</a>
        <a class="btn btn-register" href="<%= request.getContextPath() %>/jsp/register.jsp">Register</a>
        <a class="btn btn-admin" href="<%= request.getContextPath() %>/jsp/adminLogin.jsp">Admin Login</a>
    </div>

</body>
</html>