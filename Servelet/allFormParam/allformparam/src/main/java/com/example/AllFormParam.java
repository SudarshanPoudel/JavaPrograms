package com.example;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

import java.io.*;
import java.util.Enumeration;


public class AllFormParam extends HttpServlet 
{
    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException
    {
        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        Enumeration params = req.getParameterNames();

        ServletConfig config = getServletConfig();
        String heading = config.getInitParameter("heading");
        pw.println("<html><body> <h1>" + heading +" </h1>");
        pw.println("<table border='2'> <thead> <th>key</th> <th>Value</th></thead><tbody>");
        while(params.hasMoreElements())
        {
            String key = String.valueOf(params.nextElement());
            String[] vals = req.getParameterValues(key);

            for(String v:vals)
            {
                pw.println("<tr><td>" + key + "</td><td>" + v + "</td></tr>");
            }

        }

        pw.println("</tbody></table></body></html>");
        pw.close();
    }
    
}
