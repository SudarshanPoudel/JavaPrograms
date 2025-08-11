package com.cookie;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class GetCookie extends HttpServlet
{
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException
    {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        Cookie[] cks = req.getCookies();
        String name = "";
        
        for(Cookie c:cks)
        {
            if(c.getName().equals("name")){
                name = c.getValue();
            }
        }

        out.println("<h1>Welcome " + name + ", Again!</h1>");
        out.close();
    }
    
}
