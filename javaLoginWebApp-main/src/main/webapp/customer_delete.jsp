<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Delete Customer</title>
</head>
<body>
<h1>Delete Customer</h1>

<form action="<c:url value='/deleteCustomer' />" method="post"
      onsubmit="return confirm('Are you sure you want to delete this customer?');">
    <label>Select Customer ID:
        <select name="id" required>
            <option value="">-- choose --</option>
            <c:forEach var="custId" items="${customerIds}">
                <option value="${custId}">${custId}</option>
            </c:forEach>
        </select>
    </label>
    <button type="submit">Delete</button>
</form>

<br/>
<a href="<c:url value='/customers' />">Back to Customer List</a>

</body>
</html>
