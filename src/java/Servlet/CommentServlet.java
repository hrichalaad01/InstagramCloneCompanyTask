package Servlet;

import Model.CommentDAO;
import javax.servlet.http.*;
import java.io.IOException;

public class CommentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        HttpSession session = req.getSession(false);
        int userId = (int) session.getAttribute("userId");

        int postId = Integer.parseInt(req.getParameter("postId"));
        String comment = req.getParameter("comment");

        CommentDAO.addComment(userId, postId, comment);
        res.sendRedirect("FeedServlet");
    }
}
