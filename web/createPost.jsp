<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Create Post | Instagram Clone</title>
    <link rel="stylesheet" href="CSS/CreatePost.css">
</head>
<body>

<div class="container">
    <h2>Create New Post</h2>

    <form action="CreatePostServlet" method="post">
        <input type="text" name="imageUrl" placeholder="Image URL" required>
        <textarea name="caption" placeholder="Write a caption..." required></textarea>
        <button type="submit">Post</button>
    </form>

    <a href="home.jsp" class="back">← Back to Feed</a>
</div>

</body>
</html>
