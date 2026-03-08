<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="jakarta.servlet.http.Cookie" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Read Cookie</title>
</head>
<body>

<h3>Reading the cookies</h3>

<%
Cookie[] cookies = request.getCookies();  // get cookies from browser

if (cookies != null) {
    for (int i = 0; i < cookies.length; i++) {
        out.println("Cookie Name: " + cookies[i].getName() + "<br>");
        out.println("Cookie Value: " + cookies[i].getValue() + "<br><br>");
    }
} else {
    out.println("No cookies found.");
}
%>

<a href="deletecookie.jsp">Click here</a> to delete the cookie

</body>
</html>