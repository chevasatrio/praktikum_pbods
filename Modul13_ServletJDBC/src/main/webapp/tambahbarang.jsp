<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="classes.HtmlUtil"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Tambah Barang</title>
    </head>
    <body>
        <h2>Tambah Barang</h2>

        <% if (request.getAttribute("error") != null) { %>
            <p style="color: red;">Error: <%= HtmlUtil.escape(request.getAttribute("error")) %></p>
        <% } %>

        <form method="post" action="BarangServlet?menu=insert">
            Nama Barang: <input type="text" name="nama" maxlength="20" required><br>
            <input type="submit" value="Tambah">
        </form>

        <p><a href="BarangServlet">Kembali ke daftar</a></p>
    </body>
</html>
