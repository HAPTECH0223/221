<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
    if (session.getAttribute("user") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<html>
<head>
    <title>Create Product</title>
</head>
<body>
<h2>Create Product</h2>
<p><a href="<c:url value='/product_read.jsp' />">Back to list</a></p>
<form action="<c:url value='/product_create.jsp' />" method="post">
    Name: <input name="name" required><br>
    Description: <input name="description" required><br>
    Color: <input name="color" required><br>
    Size: <input name="size" required><br>
    Price: <input name="price" type="number" step="0.01" min="0" required><br>
    <button type="submit">Add Product</button>
</form>

</body>
</html>
