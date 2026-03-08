<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="jakarta.servlet.http.Cookie" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Set Cookie</title>
</head>
<body>

<%
String name = request.getParameter("name");
String city = request.getParameter("city");

if (name != null && city != null) {
    Cookie cname = new Cookie("name", name);
    Cookie ccity = new Cookie("city", city);

    cname.setMaxAge(60 * 60 * 24);
    ccity.setMaxAge(60 * 60 * 24);

    response.addCookie(cname);
    response.addCookie(ccity);
}
 %>
<h1>this is create cookie page</h1>
<a href="readcookie.jsp">Click here</a> to read the cookie

</body>
</html>






<!-- User clicks login
        |
        v
Browser ──request──> Server (JSP runs)
Browser <─response── Server (Set-Cookie)
        |
        v
Browser stores cookie -->

