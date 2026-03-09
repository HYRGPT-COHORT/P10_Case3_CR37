<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>Error</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css" />
    <style>
        .error-container { max-width:700px; margin:80px auto; padding:24px; border:1px solid #ddd; background:#fff; }
        .error-container h1 { color:#c00; }
    </style>
</head>
<body>
<div class="error-container">
    <h1>Something went wrong</h1>
    <p>${errorMessage}</p>
    <p><a href="${pageContext.request.contextPath}/">Return to Home</a></p>
</div>
</body>
</html>
