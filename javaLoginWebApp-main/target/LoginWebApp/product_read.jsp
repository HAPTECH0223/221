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
    <title>Product List</title>
</head>
<body>

<h2>Products</h2>

<p>
    <a href="<c:url value='/index.jsp' />">Home</a> |
    <a href="<c:url value='/product_create.jsp' />">Create Product</a>
</p>

<table border="1" cellpadding="6" cellspacing="0">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Description</th>
        <th>Color</th>
        <th>Size</th>
        <th>Price</th>
        <th>Actions</th>
    </tr>

    <c:forEach var="p" items="${products}">
        <tr>
            <td>${p.productId}</td>
            <td>${p.name}</td>
            <td>${p.description}</td>
            <td>${p.color}</td>
            <td>${p.size}</td>
            <td>${p.price}</td>
            <td>
                <a href="<c:url value='/product_update.jsp'><c:param name='id' value='${p.productId}'/></c:url>">Update</a>
                |
                <form action="<c:url value='/product_delete.jsp'/>" method="post" style="display:inline;">
                    <input type="hidden" name="id" value="${p.productId}">
                    <button type="submit">Delete</button>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>

</body>
</html>