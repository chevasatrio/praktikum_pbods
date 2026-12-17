<%-- 
    Document   : index
    Created on : 3 Dec 2026, 11.01.10
    Author     : Chevasatrio
--%>

<%-- comment -->
<%   %>
<%--<%= =%> --%>

<%@page contentType="text/html" pageEncoding="UTF-8" language="java"%>

<%
    request.setCharacterEncoding("UTF-8"); 
    
    String nama = request.getParameter("nama");
    int nilai = 0;
    boolean valid = true;
    
try {
    nilai = Integer.parseInt(request.getParameter("nilai"));
}catch (NumberFormatException e) {
    valid = false;
}
%>
    
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Hasil Penilaian</title>
    </head>
    <body>
        <h1>Hasil Penelitian</h1>
        <% if (!valid) { %>
            <p>Nilai harus berupa angka</p>
        <% } else {
            String grade;
            if (nilai >= 80) grade = "A";
            else if (nilai >= 70) grade = "B";
            else if (nilai >= 60) grade = "C";
            else grade = "D";
        %>
        <p>Nama : <%= nama %></p>
        <p>Nilai : <%= nilai %></p>
        <p>Grade : <%= grade %></p>
        <p>Status : <%= nilai >= 60 ? "Lulus" : "Tidak Lulus"%></p>
        <% } %>
        <a href="form.html">Kembali ke form</a>
    </body>
</html>
