<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="classes.Barang"%>
<%@page import="classes.HtmlUtil"%>
<%
    Barang barang = (Barang) request.getAttribute("barang");
    if (barang == null) { response.sendRedirect("BarangServlet");
        return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Edit Barang</title>
    </head>
    <body>
        <h2>Edit Barang</h2>

        <% if (request.getAttribute("error") != null) {%>
        <p style="color: red;">Error: <%= HtmlUtil.escape(request.getAttribute("error"))%></p>
        <% }%>

        <form method="post" action="BarangServlet?menu=update&id=<%= barang.getId()%>">
            Nama Barang: <input type="text" name="nama" value="<%= HtmlUtil.escape(barang.getNama())%>" maxlength="20" required><br>
            <input type="submit" value="Simpan">
        </form>

        <p><a href="BarangServlet">Kembali ke daftar</a></p>
    </body>
</html>
