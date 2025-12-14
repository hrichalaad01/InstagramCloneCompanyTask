package Servlet;

import DTO.RegisterDTO;
import Model.LoginAuthenticator;
import java.io.IOException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        RegisterDTO user = new RegisterDTO();
        user.setEmail(email);
        user.setPassword(password); 

        LoginAuthenticator auth = new LoginAuthenticator();
        int id = 0;
        try {
            id = auth.isLogin(user);
        } catch (SQLException ex) {
            Logger.getLogger(LoginServlet.class.getName()).log(Level.SEVERE, null, ex);
        }

        if (id != 0) {
            System.out.println("✅ Login success for: " + email);
            HttpSession session = request.getSession();
            session.setAttribute("userId", id);
            session.setAttribute("userEmail", email);
            response.sendRedirect("FeedServlet");
        } else {
            System.out.println("❌ Login failed for: " + email);
            response.sendRedirect("Login.jsp?error=1");
        }
    }
}
