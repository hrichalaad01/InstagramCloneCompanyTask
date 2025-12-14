package Servlet;

import Model.FollowDAO;
import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

public class ProfileServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        int profileUserId = Integer.parseInt(request.getParameter("userId"));
        int loggedInUserId = (int) session.getAttribute("userId");

        request.setAttribute("followers", FollowDAO.countFollowers(profileUserId));
        request.setAttribute("following", FollowDAO.countFollowing(profileUserId));
        request.setAttribute("isFollowing",
                FollowDAO.isFollowing(loggedInUserId, profileUserId));

        request.getRequestDispatcher("profile.jsp").forward(request, response);
    }
}
