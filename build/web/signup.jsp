<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Sign Up | Instagram Clone</title>
    <link rel="stylesheet" href="CSS/signup.css">
</head>
<body>

<div class="signup-container">
    <div class="signup-box">
        <h2>Instagram</h2>
        <p class="subtitle">Sign up to see photos and videos from your friends.</p>

        <%
            String error = request.getParameter("error");
            if (error != null) {
        %>
            <p class="error">Email already registered</p>
        <% } %>

        <form action="RegisterServlet" method="post">
            <input type="text" name="username" placeholder="Username" required>

            <input type="email" name="email" placeholder="Email address" required>

            <input type="password" name="password" placeholder="Password" required>

            <button type="submit">Sign Up</button>
        </form>

        <p class="login-text">
            Have an account?
            <a href="Login.jsp">Log in</a>
        </p>
    </div>
</div>

</body>
</html>
