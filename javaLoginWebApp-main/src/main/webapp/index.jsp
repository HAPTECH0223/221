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
            Create Product
        </a>
    </li>

    <li>
        <a href="<%= request.getContextPath() %>/customers">
            Find Customers
        </a>
    </li>

    <li>
        <a href="<%= request.getContextPath() %>/product/read">
            View Products
        </a>
    </li>
</ul>

<br>

<a href="<%= request.getContextPath() %>/logout">Logout</a>

</body>
</html>
