package servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// 15.2 Session: login membuat session, logout menghancurkannya
@WebServlet(name = "LoginServlet", urlPatterns = {"/LoginServlet"})
public class LoginServlet extends HttpServlet {
    

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (request.getParameter("logout") != null) {
            request.getSession().invalidate();                  // logout: session dihapus
            request.setAttribute("info", "Anda sudah logout.");
        }
        request.getRequestDispatcher("form_login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String username = request.getParameter("user");
        String password = request.getParameter("pass");

        if ("admin".equals(username) && "admin123".equals(password)) {
            request.getSession().setAttribute("username", username);   // login: session dibuat
            response.sendRedirect("BarangServlet");
        } else {
            request.setAttribute("error", "Username atau password salah.");
            request.getRequestDispatcher("form_login.jsp").forward(request, response);
        }
    }
}
