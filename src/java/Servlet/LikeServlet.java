package Servlet;

import Model.LikeDAO;
import javax.servlet.http.*;
import java.io.IOException;

public class LikeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        HttpSession session = req.getSession(false);
        int userId = (int) session.getAttribute("userId");
        int postId = Integer.parseInt(req.getParameter("postId"));

        if (LikeDAO.isLiked(userId, postId)) {
            LikeDAO.unlike(userId, postId);
        } else {
            LikeDAO.like(userId, postId);
        }

        res.sendRedirect("FeedServlet");
    }
}
