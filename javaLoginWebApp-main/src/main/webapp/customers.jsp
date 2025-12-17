<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Customer Page</title>
</head>
<body>
<h1>Customer List</h1>

<a href="<c:url value='/index.jsp' />">Home</a>

<table border="1" cellpadding="5" cellspacing="0">
    <tr>
        <th>ID</th>
        <th>First Name</th>
        <th>Last Name</th>
        <th>Email</th>
        <th>Actions</th>
    </tr>

    <c:forEach var="cust" items="${customers}">
        <tr>
            <td>${cust.ID}</td>
            <td>${cust.firstName}</td>
            <td>${cust.lastName}</td>
            <td>${cust.email}</td>
            <td>
                <a href="<c:url value='/customer/update'><c:param name='id' value='${cust.ID}'/></c:url>">Update</a>
                |
                <form action="<c:url value='/deleteCustomer'/>" method="post" style="display:inline;">
                    <input type="hidden" name="id" value="${cust.ID}">
                    <button type="submit" onclick="return confirm('Are you sure you want to delete this customer?');">Delete</button>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>

<hr/>

<h2>Add New Customer</h2>
<form action="<c:url value='/customers' />" method="post">
    <label>First Name:
        <input type="text" name="firstName" />
    </label><br/><br/>

    <label>Last Name:
        <input type="text" name="lastName" />
    </label><br/><br/>

    <label>Email:
        <input type="text" name="email" />
    </label><br/><br/>

    <input type="submit" value="Save Customer" />
</form>

</body>
</html>
