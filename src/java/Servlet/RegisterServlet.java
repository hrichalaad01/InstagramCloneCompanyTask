package Servlet;

import DTO.RegisterDTO;
import Model.RegisterAuthenticator;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import utils.PasswordHasher;

public class RegisterServlet extends HttpServlet {
    
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("home.html");
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        System.out.println("name : " + username);
        System.out.println("email : " + email);

        if (password == null || password.isEmpty()) {
            System.out.println("Password fields cannot be null or empty!");
            response.sendRedirect("home.html"); 
            return;
        }
        
        String hashedPassword = PasswordHasher.hashPassword(password);
        
        RegisterDTO user = new RegisterDTO();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(hashedPassword);

        RegisterAuthenticator auth = new RegisterAuthenticator();
        boolean reg = auth.isRegister(user);

        if (reg) {
            response.sendRedirect("Login.jsp");
        } else {
            System.out.println("Registration failed!");
            response.sendRedirect("Login.jsp");
        }
    }
}