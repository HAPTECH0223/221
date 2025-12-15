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
    <title>Update Product</title>
</head>
<body>
<h2>Update Product</h2>

<p><a href="<c:url value='/product_read.jsp' />">Back to list</a></p>

<!-- Step 1: pick an ID (GET) -->
<form action="<c:url value='/product_update.jsp' />" method="get">
    Select Product ID:
    <select name="id" required>
        <option value="">-- choose --</option>
        <c:forEach var="pid" items="${productIds}">
            <option value="${pid}" <c:if test="${pid == selectedId}">selected</c:if>>${pid}</option>
        </c:forEach>
    </select>
    <button type="submit">Load</button>
</form>

<hr>

<!-- Step 2: update (POST) -->
<c:if test="${not empty selectedProduct}">
    <form action="<c:url value='/product_update.jsp' />" method="post">
        <input type="hidden" name="id" value="${selectedProduct.productId}">

        Name: <input name="name" value="${selectedProduct.name}" required><br>
        Description: <input name="description" value="${selectedProduct.description}" required><br>
        Color: <input name="color" value="${selectedProduct.color}" required><br>
        Size: <input name="size" value="${selectedProduct.size}" required><br>
        Price: <input name="price" type="number" step="0.01" min="0" value="${selectedProduct.price}" required><br>

        <button type="submit">Update</button>
    </form>
</c:if>

<c:if test="${empty selectedProduct && not empty selectedId}">
    <p><b>No product found</b> for ID ${selectedId}.</p>
</c:if>

</body>
</html>
