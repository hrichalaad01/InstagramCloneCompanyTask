package Servlet;

import Model.PostDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;

public class CreatePostServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        int userId = (int) session.getAttribute("userId");
        String imageUrl = request.getParameter("imageUrl");
        String caption = request.getParameter("caption");

        if (imageUrl == null || caption == null ||
            imageUrl.trim().isEmpty() || caption.trim().isEmpty()) {
            response.sendRedirect("createPost.jsp");
            return;
        }

        boolean success = PostDAO.createPost(userId, imageUrl, caption);

        if (success) {
            response.sendRedirect("FeedServlet");
        } else {
            response.sendRedirect("createPost.jsp");
        }
    }
}
