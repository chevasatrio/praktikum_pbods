package servlets;

import classes.HtmlUtil;
import classes.JDBC;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// 13.2 Uji koneksi database: setiap dibuka, insert 1 barang "PC"
@WebServlet(name = "TestServlet", urlPatterns = {"/TestServlet"})
public class TestServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        if (request.getSession().getAttribute("username") == null) {
            response.sendRedirect("LoginServlet");
            return;
        }
        
        JDBC db = new JDBC();
        db.runQuery("INSERT INTO barang (nama) VALUES (?)", "PC");

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head><title>Servlet Test</title></head>");
            out.println("<body>");
            out.println(HtmlUtil.escape(db.getMessage()) + "<br>");
            out.println("<a href=\"BarangServlet\">Lihat daftar barang</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
