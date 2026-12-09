<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="classes.HtmlUtil"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Modul 13 - Servlet &amp; JDBC</title>
    </head>
    <body>
        <h1>Modul 13 - Servlet &amp; JDBC</h1>

        <h2>13.1 Servlet</h2>
        <form method="get" action="PrakServlet">
            NIM: <input type="text" name="nim"><br>
            Nama: <input type="text" name="nama"><br>
            <input type="submit" value="Kirim">
        </form>

        <%-- Muncul hanya setelah PrakServlet mengirim data balik --%>
        <% if (request.getAttribute("nim") != null) { %>
            <p>
                <%= HtmlUtil.escape(request.getAttribute("nim")) %><br>
                <%= HtmlUtil.escape(request.getAttribute("nama")) %>
            </p>
        <% } %>

        <h2>13.2 - 13.4 JDBC</h2>
        <ul>
            <li><a href="TestServlet">TestServlet</a> - uji koneksi + insert "PC"</li>
            <li><a href="BarangServlet">Daftar barang</a></li>
            <li><a href="BarangServlet?menu=add">Tambah barang</a></li>
        </ul>
    </body>
</html>
