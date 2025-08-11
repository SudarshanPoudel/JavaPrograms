package com.example;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class formSubmit extends HttpServlet
{
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
        throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();
        String firstName = req.getParameter("fname");
        String lastName = req.getParameter("lname");
        pw.println("<h1>Hello " + firstName + " " + lastName + "<br> From servlet </h1>");
        pw.close();
    }
}
