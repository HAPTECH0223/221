<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Update Customer</title>
</head>
<body>
<h1>Update Customer</h1>

<!-- STEP 1: SELECT CUSTOMER (GET request) -->
<form action="<c:url value='/customer/update' />" method="get">
    <label>Select Customer ID:
        <select name="id" required>
            <option value="">-- choose --</option>
            <c:forEach var="custId" items="${customerIds}">
                <option value="${custId}" <c:if test="${custId == selectedId}">selected</c:if>>${custId}</option>
            </c:forEach>
        </select>
    </label>
    <button type="submit">Load</button>
</form>

<hr/>

<!-- STEP 2: UPDATE CUSTOMER (POST request) -->
<c:if test="${not empty selectedCustomer}">
    <h2>Edit Customer Details</h2>
    <form action="<c:url value='/customer/update' />" method="post">
        <input type="hidden" name="id" value="${selectedCustomer.ID}">

        <label>First Name:
            <input type="text" name="firstName" value="${selectedCustomer.firstName}" required>
        </label><br/><br/>

        <label>Last Name:
            <input type="text" name="lastName" value="${selectedCustomer.lastName}" required>
        </label><br/><br/>

        <label>Email:
            <input type="email" name="email" value="${selectedCustomer.email}" required>
        </label><br/><br/>

        <button type="submit">Update Customer</button>
    </form>
</c:if>

<!-- ERROR HANDLING -->
<c:if test="${empty selectedCustomer && not empty selectedId}">
    <p style="color: red;"><b>No customer found</b> for ID ${selectedId}.</p>
</c:if>

<br/>
<a href="<c:url value='/customers' />">Back to Customer List</a>

</body>
</html>
