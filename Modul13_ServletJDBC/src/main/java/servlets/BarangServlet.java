package servlets;

import classes.Barang;
import classes.JDBC;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// 13.3 & 13.4 daftar dan tambah | 14.2 & 14.3 edit, update, hapus | 15.2 hanya untuk user yang sudah login
@WebServlet(name = "BarangServlet", urlPatterns = {"/BarangServlet"})
public class BarangServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        // 15.2 Penjaga pintu: belum login -> kembali ke halaman login
        if (request.getSession().getAttribute("username") == null) {
            response.sendRedirect("LoginServlet");
            return;
        }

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

        } else if ("edit".equals(menu)) {               // 14.2 tampilkan form edit (terisi data lama)
            Barang barang = db.getBarangById(parseId(request.getParameter("id")));
            if (barang == null) {                       // id tidak ada / bukan angka
                response.sendRedirect("BarangServlet");
                return;
            }
            tampilkanFormEdit(request, response, barang, null);

        } else if ("update".equals(menu)) {             // 14.2 simpan perubahan
            int id = parseId(request.getParameter("id"));
            String nama = request.getParameter("nama");
            if (id < 0) {
                response.sendRedirect("BarangServlet");
                return;
            }
            if (nama == null || nama.isBlank() || nama.trim().length() > 20) {
                tampilkanFormEdit(request, response, new Barang(id, nama == null ? "" : nama),
                        "Nama barang wajib diisi, maksimal 20 karakter.");
                return;
            }
            db.runQuery("UPDATE barang SET nama = ? WHERE id = ?", nama.trim(), id);
            if (!db.isSukses()) {
                tampilkanFormEdit(request, response, new Barang(id, nama.trim()), db.getMessage());
                return;
            }
            response.sendRedirect("BarangServlet");

        } else if ("del".equals(menu)) {                // 14.3 hapus data
            int id = parseId(request.getParameter("id"));
            db.runQuery("DELETE FROM barang WHERE id = ?", id);
            response.sendRedirect("BarangServlet");

        } else {                                        // tampilkan daftar barang
            request.setAttribute("list", db.getDaftarBarang());
            if (!db.isSukses()) {
                request.setAttribute("error", db.getMessage());
            }
            request.getRequestDispatcher("daftarbarang.jsp").forward(request, response);
        }
    }

    // Mengubah teks id menjadi angka. Kalau bukan angka -> -1 (konsep try-catch Modul 10)
    private int parseId(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void tampilkanFormEdit(HttpServletRequest request, HttpServletResponse response,
            Barang barang, String error) throws ServletException, IOException {
        request.setAttribute("barang", barang);
        if (error != null) {
            request.setAttribute("error", error);
        }
        request.getRequestDispatcher("editbarang.jsp").forward(request, response);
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