package com.cookie;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class SetCookie extends HttpServlet
{
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException
    {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String name = req.getParameter("name");
        out.println("<h1>Welcome " + name + "</h1>");
        Cookie ck = new Cookie("name", name);
        ck.setMaxAge(10);
        res.addCookie(ck);

        out.println("<form action='get-cookie' method='POST'><button type='submit'>Check It </button></form>");
        out.close();
    }
    
}
