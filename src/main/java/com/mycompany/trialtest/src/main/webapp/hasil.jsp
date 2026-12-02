<%-- 
    Document   : hasil
    Created on : 3 Dec 2026, 01.25.35
    Author     : Chevasatrio
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    request.setCharacterEncoding("UTF-8");   // agar huruf/karakter khusus terbaca benar

    // Mengambil data yang dikirim dari form (name="nama" dan name="nilai")
    String nama = request.getParameter("nama");
    int nilai = 0;
    boolean valid = true;

    try {
        nilai = Integer.parseInt(request.getParameter("nilai"));
    } catch (NumberFormatException e) {
        valid = false;   // kosong atau bukan angka
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <title>Hasil Penilaian</title>
    </head>
    <body>
        <h2>Hasil Penilaian</h2>
        <% if (!valid) { %>
            <p>Nilai harus berupa angka.</p>
        <% } else {
               String grade;
               if (nilai >= 80)      grade = "A";
               else if (nilai >= 70) grade = "B";
               else if (nilai >= 60) grade = "C";
               else                  grade = "D";
        %>
            <p>Nama   : <%= nama %></p>
            <p>Nilai  : <%= nilai %></p>
            <p>Grade  : <%= grade %></p>
            <p>Status : <%= nilai >= 60 ? "Lulus" : "Tidak lulus" %></p>
        <% } %>
        <a href="form.html">Kembali ke form</a>
    </body>
</html>
