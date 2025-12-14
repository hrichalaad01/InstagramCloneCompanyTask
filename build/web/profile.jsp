<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>User Profile</title>
    <link rel="stylesheet" href="CSS/profile.css">
</head>
<body>

<%
    Boolean isFollowingObj = (Boolean) request.getAttribute("isFollowing");
    boolean isFollowing = (isFollowingObj != null) ? isFollowingObj : false;
%>

<div class="profile-container">

    <div class="profile-header">
        <h2>User Profile</h2>
    </div>

    <div class="profile-stats">
        <div class="stat">
            <span class="count">${followers}</span>
            <span class="label">followers</span>
        </div>
        <div class="stat">
            <span class="count">${following}</span>
            <span class="label">following</span>
        </div>
    </div>

    <% if (isFollowing) { %>
        <a class="follow-btn unfollow"
           href="FollowServlet?userId=${param.userId}">
            Unfollow
        </a>
    <% } else { %>
        <a class="follow-btn"
           href="FollowServlet?userId=${param.userId}">
            Follow
        </a>
    <% } %>
    <a class="back-link" href="FeedServlet">
        ← Back to Feed
    </a>

</div>

</body>
</html>
