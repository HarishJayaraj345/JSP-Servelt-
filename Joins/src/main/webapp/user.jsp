s<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*, model.CombinedData" %>

<html>
<head>
    <title>User List</title>
</head>
<body>

<h2>User Details</h2>

<table border="1">
    <tr>
        <th>Name</th>
        <th>Mobile</th>
        <th>Address</th>
    </tr>

    <%
        List<CombinedData> users = (List<CombinedData>) request.getAttribute("users");

        if (users != null) {
            for (CombinedData u : users) {
    %>
    <tr>
        <td><%= u.getName() %></td>
        <td><%= u.getMobile() %></td>
        <td><%= u.getAddress() %></td>
    </tr>
    <% 
            }
        }
    %>

</table>

</body>
</html>