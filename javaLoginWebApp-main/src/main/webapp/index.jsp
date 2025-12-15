<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
</head>
<body>

<h1>Welcome, admin!</h1>
<p>You are now logged in.</p>

<h2>Admin Actions</h2>

<ul>
    <li>
        <a href="<%= request.getContextPath() %>/product_create.jsp">
            Order Shoes
        </a>
    </li>

    <li>
        <a href="<%= request.getContextPath() %>/customers.jsp">
            Find Customers
        </a>
    </li>

    <li>
        <a href="<%= request.getContextPath() %>/product_read.jsp">
            Find Orders
        </a>
    </li>
</ul>

<br>

<a href="<%= request.getContextPath() %>/logout">Logout</a>

</body>
</html>
