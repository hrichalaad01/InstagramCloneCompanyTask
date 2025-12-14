package Servlet;

import Model.FollowDAO;
import java.io.IOException;
import javax.servlet.http.*;

public class FollowServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        int loggedInUser = (int) session.getAttribute("userId");
        int profileUser = Integer.parseInt(request.getParameter("userId"));

        if (loggedInUser != profileUser) {
            if (FollowDAO.isFollowing(loggedInUser, profileUser)) {
                FollowDAO.unfollow(loggedInUser, profileUser);
            } else {
                FollowDAO.follow(loggedInUser, profileUser);
            }
        }

        response.sendRedirect("ProfileServlet?userId=" + profileUser);
    }
}
