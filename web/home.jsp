<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page import="DTO.PostDTO" %>
<%@ page import="DTO.CommentDTO" %>

<!DOCTYPE html>
<html>
<head>
    <title>Home | Instagram Clone</title>
    <link rel="stylesheet" href="CSS/home.css">
</head>
<body>

<div class="navbar">
    <div class="logo">Instagram</div>
    <div class="nav-links">
        <a href="ProfileServlet?userId=${sessionScope.userId}">Profile</a>
        <a href="createPost.jsp">Create Post</a>
        <a href="LogoutServlet">Logout</a>
    </div>
</div>

<div class="feed-container">

<%
    List<PostDTO> posts = (List<PostDTO>) request.getAttribute("posts");
    if (posts == null || posts.isEmpty()) {
%>
    <p class="no-posts">No posts to show</p>
<%
    } else {
        for (PostDTO post : posts) {
%>

    <div class="post-card">

        <div class="post-header">
            <span class="username"><%= post.getUsername() %></span>
        </div>

        <img src="<%= post.getImageUrl() %>" class="post-image">

        <div class="post-body">
            <p class="caption"><%= post.getCaption() %></p>
        </div>

        <div class="post-actions">
            <a href="LikeServlet?postId=<%= post.getPostId() %>">
                <%= post.isLikedByUser() ? "💔 Unlike" : "❤️ Like" %>
            </a>
            <span class="like-count">
                <%= post.getLikeCount() %> likes
            </span>
        </div>

        <div class="comments">
            <%
                if (post.getComments() != null && !post.getComments().isEmpty()) {
                    for (CommentDTO c : post.getComments()) {
            %>
                <p><b><%= c.getUsername() %></b> <%= c.getText() %></p>
            <%
                    }
                }
            %>
        </div>

        <form action="CommentServlet" method="post" class="comment-form">
            <input type="hidden" name="postId" value="<%= post.getPostId() %>">
            <input type="text" name="comment" placeholder="Add a comment..." required>
            <button type="submit">Post</button>
        </form>

    </div>

<%
        }
    }
%>

</div>
</body>
</html>
