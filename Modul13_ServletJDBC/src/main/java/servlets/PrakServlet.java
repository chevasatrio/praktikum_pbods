package servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// 13.1 Servlet sebagai controller: terima data dari index.jsp, olah, kirim balik
@WebServlet(name = "PrakServlet", urlPatterns = {"/PrakServlet"})
public class PrakServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String nim = request.getParameter("nim");
        String nama = request.getParameter("nama");

        request.setAttribute("nim", "NIM Anda adalah: " + nim);
        request.setAttribute("nama", "Nama Anda adalah: " + nama);
        request.getRequestDispatcher("index.jsp").forward(request, response);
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
