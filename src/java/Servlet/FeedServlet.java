package Servlet;

import Model.PostDAO;
import DTO.PostDTO;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.*;

public class FeedServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        int userId = (int) session.getAttribute("userId");

        List<PostDTO> posts = PostDAO.getAllPosts(userId);

        request.setAttribute("posts", posts);
        request.getRequestDispatcher("home.jsp")
               .forward(request, response);
    }
}
