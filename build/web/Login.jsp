<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login | Instagram Clone</title>
    <link rel="stylesheet" href="CSS/login.css">
</head>
<body>

<div class="login-container">
    <div class="login-box">
        <h2>Instagram</h2>

        <%
            String error = request.getParameter("error");
            if (error != null) {
        %>
            <p class="error">Invalid email or password</p>
        <% } %>

        <form action="LoginServlet" method="post">
            <input type="email" name="email" placeholder="Email" required>

            <input type="password" name="password" placeholder="Password" required>

            <button type="submit">Log In</button>
        </form>

        <div class="divider">
            <span>OR</span>
        </div>

        <p class="signup-text">
            Don't have an account?
            <a href="signup.jsp">Sign up</a>
        </p>
    </div>
</div>

</body>
</html>
