<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>EMI Success</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<div class="container text-center mt-5">

    <h2 class="text-success">EMI Paid Successfully ✅</h2>

    <p class="mt-3">
        <a href="<%= request.getContextPath() %>/jsp/userDashboard.jsp"
           class="btn btn-primary">Back to Dashboard</a>

        <a href="<%= request.getContextPath() %>/jsp/paymentHistory.jsp"
           class="btn btn-info">View History</a>
    </p>

</div>

</body>
</html>