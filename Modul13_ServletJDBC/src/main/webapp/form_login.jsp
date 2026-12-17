<%-- 
    Document   : form_login.jsp
    Created on : 17 Dec 2026, 12.01.42
    Author     : Chevasatrio
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login Admin</title>
    </head>-
    <body>
        <h2>Login Pengelolaan Barang</h2>
        <% if (request.getAttribute("error") != null) {%>
        <p style="color: red;"><%= request.getAttribute("error")%></p>
        <% }%>
        <% if (request.getAttribute("info") != null) {%>
        <p style="color: green;"><%= request.getAttribute("info")%></p>
        <% }%>
        <form action="LoginServlet" method="POST">
            Username: <input type="text" name="user"><br><br>
            Password: <input type="password" name="pass"><br><br>
            <button type="submit">Login</button>
        </form>
    </body>
</html>