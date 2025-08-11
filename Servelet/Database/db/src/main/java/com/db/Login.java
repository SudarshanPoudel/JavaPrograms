package com.db;

import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.*;
import java.sql.*;

public class Login extends HttpServlet
{
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException
    {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        if(username == null || password == null){
            out.println("Username or password missing");
            out.close();
            return;
        }

        String dbName = "";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "s650");
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Users WHERE username=? AND password=?;");

            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                dbName = rs.getString("username");
            }
            rs.close();
            stmt.close();
            conn.close();
        }
        catch(SQLException se){
            System.out.println("SQL ERROR" + se);
        }
        catch(ClassNotFoundException cs){
            System.out.println("Driver not found");
        }


        if(dbName.equals(username))
        {
            out.println("Welcome " + username);
        }
        else{
            out.println("Invalid creds, Login again");
        }

        out.close();
    }
    
}
