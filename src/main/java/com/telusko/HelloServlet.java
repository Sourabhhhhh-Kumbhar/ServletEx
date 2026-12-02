package com.telusko;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class HelloServlet extends HttpServlet
{
    public void service(HttpServletRequest req, HttpServletResponse res) throws IOException
    {
        System.out.println("In Service");

        //res.getWriter().println("Hello World!!!!"); //Thats th first way to print

//        PrintWriter out = res.getWriter();
//        out.println("Hello World!!!!");         //Every time u print u just say out.println()

        res.setContentType("text/html");

        PrintWriter out = res.getWriter();
        out.println("<h2><b>Hello World!</b></h2>");
    }
}
