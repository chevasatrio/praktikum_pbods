<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="classes.Barang"%>
<%@page import="classes.HtmlUtil"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Daftar Barang</title>
    </head>
    <body>
        <h2>Daftar Barang</h2>

        <p>Login sebagai: <b><%= HtmlUtil.escape(session.getAttribute("username"))%></b> |
            <a href="LoginServlet?logout">Logout</a></p>

        <% if (request.getAttribute("error") != null) {%>
        <p style="color: red;">Error: <%= HtmlUtil.escape(request.getAttribute("error"))%></p>
        <% } %>

        <table border="1" cellpadding="6">
            <tr>
                <th>ID</th>
                <th>Nama</th>
            </tr>
            <%
                List<Barang> list = (List<Barang>) request.getAttribute("list");
                if (list != null) {
                    for (Barang b : list) {
            %>
            <tr>
                <td><%= b.getId()%></td>
                <td><%= HtmlUtil.escape(b.getNama())%></td>
                <td>
                    <a href = "BarangServlet?menu=edit&id=<%= b.getId()%>">Edit</a>|
                    <a href="BarangServlet?menu=del&id=<%= b.getId()%>"
                       onclick="return confirm('Hapus barang ini ?')";> Hapus </a> 
                </td>
            </tr>
            <%
                    }
                }
            %>
        </table>

        <p>
            <a href="BarangServlet?menu=add">+ Tambah barang</a> |
            <a href="index.jsp">Menu</a>
        </p>
    </body>
</html>
