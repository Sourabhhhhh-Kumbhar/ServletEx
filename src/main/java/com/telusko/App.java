package com.telusko;

import org.apache.catalina.Context;
import org.apache.catalina.startup.Tomcat;

public class App
{
    public static void main(String[] args) throws Exception
    {
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(8080);
        tomcat.getConnector(); // required in Tomcat 9+

        Context context = tomcat.addContext("", null);

        String servletName = "HelloServlet";
        Tomcat.addServlet(context, servletName, new HelloServlet());
        context.addServletMappingDecoded("/hello", servletName);

        tomcat.start();
        tomcat.getServer().await();
    }
}