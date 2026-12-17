<%-- 
    Document   : hasil
    Created on : 3 Dec 2026, 12.01.52
    Author     : Chevasatrio
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<% 
    request.setCharacterEncoding("UTF-8");
    
    String nama = request.getParameter("nama");
    String nilaiStr = request.getParameter("nilai");
    
    boolean adaData = (nama != null && nilaiStr != null);
    
    int nilai = 0;
    boolean valid = true;
    if (adaData){
        try {
        nilai = Integer.parseInt(nilaiStr);
     } catch (NumberFormatException e){
        valid = false;
     }
     nama = nama.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Hasil Penilaian</title>
    </head>
    <body>
        <h1>Hasil Penilaian</h1>
        <% if (!adaData) { %>
            <p>Belum ada data. Silahkan isi form terlebih dahulu.</p>
        <% } else if (!valid){ %>
            <p>Nilai harus berupa angka.</p>
        <% } else { 
                String grade;
                if (nilai >= 80)      grade = "A";
                else if (nilai >= 70) grade = "B";
                else if (nilai >= 60) grade = "C";
                else                  grade = "D";
        %>
        
        <p>Nama  : <%= nama %></p>
        <p>Nilai : <%= nilai %></p>
        <p>Grade : <%= grade %></p>
        <p>Nilai: <%= nilai >= 60 ? "Lulus" : "Tidak Lulus" %></p>
        <% } %>
        <a href="form.html">Kembali ke form</a>
    </body>
</html>
