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
    <title>Delete Product</title>
</head>
<body>
<h2>Delete Product</h2>

<p><a href="<c:url value='/product_read.jsp' />">Back to list</a></p>

<form action="<c:url value='/product_delete.jsp' />" method="post">
    Select Product ID:
    <select name="id" required>
        <option value="">-- choose --</option>
        <c:forEach var="pid" items="${productIds}">
            <option value="${pid}">${pid}</option>
        </c:forEach>
    </select>
    <button type="submit">Delete</button>
</form>

</body>
</html>
