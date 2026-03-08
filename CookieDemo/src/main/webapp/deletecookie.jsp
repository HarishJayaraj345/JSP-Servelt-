<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="jakarta.servlet.http.Cookie" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Delete Cookie</title>
</head>
<body>

<%
Cookie ncookie = new Cookie("name", null);
ncookie.setMaxAge(0);   // delete immediately
ncookie.setPath("/");   // MUST match original path
response.addCookie(ncookie);

Cookie ccookie = new Cookie("city", null);
ccookie.setMaxAge(0);
ccookie.setPath("/");
response.addCookie(ccookie);
%>

<h3>Cookies deleted successfully</h3>

<a href="readcookie.jsp">Click here</a> to check the deletion

</body>
</html>

<!-- Cookie deletion = overwrite + expire -->