package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import db.LoginDAO;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        System.out.println("🔥 Servlet is called");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        boolean isValid = LoginDAO.validateUser(username, password);

        if (!isValid) {
            // 🔥 If user not found → CREATE USER
            LoginDAO.storeUser(username, password);
            System.out.println("New user created!");
        }

        // ✅ Store login history (optional)
        LoginDAO.storeLogin(username);

        response.sendRedirect("Home.html");
    }
}