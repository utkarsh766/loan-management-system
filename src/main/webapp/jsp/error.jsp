<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Error - LMS</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container-fluid">
        <a class="navbar-brand" href="#">LMS</a>
        <div class="d-flex">
            <a href="<%= request.getContextPath() %>/jsp/userDashboard.jsp" class="btn btn-secondary btn-sm me-2">Dashboard</a>
        </div>
    </div>
</nav>

<div class="container mt-5 text-center">
    <h2 class="text-danger">⚠️ Something went wrong!</h2>
    <p class="mt-3">Please try again later or contact support.</p>
    <a href="<%= request.getContextPath() %>/jsp/userDashboard.jsp" class="btn btn-primary mt-2">Back to Dashboard</a>
</div>

</body>
</html>