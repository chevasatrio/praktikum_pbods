<%-- 
    Document   : perulangan
    Created on : 3 Dec 2026, 01.13.40
    Author     : Chevasatrio
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Perulangan dan Kondisi</title>
    </head>
    <body>
        <h2>Tabel Angka 1 sampai 5</h2>
        <table border="1" cellpadding="6">
            <tr>
                <th>Angka</th>
                <th>Kuadrat</th>
                <th>Keterangan</th>
            </tr>
            <% for (int i = 1; i <= 5; i++) { %>
            <tr>
                <td><%= i %></td>
                <td><%= i * i %></td>
                <td>
                    <% if (i % 2 == 0) { %>
                        Genap
                    <% } else { %>
                        Ganjil
                    <% } %>
                </td>
            </tr>
            <% } %>
        </table>
    </body>
</html>

