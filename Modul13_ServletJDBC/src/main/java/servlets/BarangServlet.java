package servlets;

import classes.JDBC;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// 13.3 & 13.4 Lihat daftar barang dan tambah barang
@WebServlet(name = "BarangServlet", urlPatterns = {"/BarangServlet"})
public class BarangServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        JDBC db = new JDBC();
        String menu = request.getParameter("menu");

        if ("add".equals(menu)) {                       // tampilkan form tambah
            request.getRequestDispatcher("tambahbarang.jsp").forward(request, response);

        } else if ("insert".equals(menu)) {             // simpan data dari form
            String nama = request.getParameter("nama");
            if (nama == null || nama.isBlank() || nama.trim().length() > 20) {
                request.setAttribute("error", "Nama barang wajib diisi, maksimal 20 karakter.");
                request.getRequestDispatcher("tambahbarang.jsp").forward(request, response);
                return;
            }
            db.runQuery("INSERT INTO barang (nama) VALUES (?)", nama.trim());
            if (!db.isSukses()) {
                request.setAttribute("error", db.getMessage());
                request.getRequestDispatcher("tambahbarang.jsp").forward(request, response);
                return;
            }
            response.sendRedirect("BarangServlet");     // kembali ke daftar barang

        } else {                                        // tampilkan daftar barang
            request.setAttribute("list", db.getDaftarBarang());
            if (!db.isSukses()) {
                request.setAttribute("error", db.getMessage());
            }
            request.getRequestDispatcher("daftarbarang.jsp").forward(request, response);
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
