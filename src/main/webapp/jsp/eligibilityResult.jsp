<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Loan Eligibility Result</title>
    <style>
        body {
            font-family: Arial;
            background-color: #f7f7f7;
        }
        .container {
            width: 500px;
            margin: 100px auto;
            padding: 30px;
            background: #fff;
            border-radius: 8px;
            box-shadow: 0px 0px 12px gray;
            text-align: center;
        }
        h2 {
            margin-bottom: 20px;
        }
        .eligible {
            color: green;
            font-size: 24px;
        }
        .not-eligible {
            color: red;
            font-size: 24px;
        }
        a {
            display: inline-block;
            margin-top: 20px;
            padding: 10px 15px;
            background-color: #2196F3;
            color: white;
            text-decoration: none;
            border-radius: 4px;
        }
        a:hover {
            background-color: #1976D2;
        }
    </style>
</head>
<body>

<div class="container">
    <h2>Loan Eligibility Check</h2>

    <%
        com.lms.model.Eligibility eligibility = 
            (com.lms.model.Eligibility) request.getAttribute("eligibility");

        if (eligibility != null && eligibility.isEligible()) {
    %>
        <p class="eligible">Congratulations! You are eligible for the loan.</p>
    <%
        } else if (eligibility != null) {
    %>
        <p class="not-eligible">Sorry! You are not eligible for the loan.</p>
        <p><strong>Reason:</strong> <%= eligibility.getReason() %></p>
    <%
        } else {
    %>
        <p class="not-eligible">Eligibility information not found. Please try again.</p>
    <%
        }
    %>

    <a href="applyLoan.jsp">Apply for Loan</a>
</div>

</body>
</html>