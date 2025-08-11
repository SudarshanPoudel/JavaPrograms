<html lang="en">
<head>
    <title>Login</title>
</head>
<body> 
    <%@ page errorPage="error.jsp" %>
    <% 
        String username = request.getParameter("username");
        String password = request.getParameter("password");
    %>
    <%@ page import = "java.sql.*" %>
    <%
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "s650");
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Users WHERE username=? AND password=?;");
        stmt.setString(1, username);
        stmt.setString(2, password);

        ResultSet rs = stmt.executeQuery();
        if(!rs.next())
        {
            throw new Exception("Invalid");
        }
        else{
            out.println("WELCOME");
        }

        rs.close();
        stmt.close();
        conn.close();
    %>
</body>
</html>