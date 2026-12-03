package com.demo;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.ServletRegistration;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class WebConfig implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext ctx = sce.getServletContext();

        // <context-param>
        ctx.setInitParameter("appName", "Library Portal");

        // <servlet> and <servlet-mapping>
        ServletRegistration.Dynamic helloServlet = ctx.addServlet("hello", com.demo.HelloServlet.class);
        helloServlet.setInitParameter("greeting", "Welcome"); // <init-param>
        helloServlet.setLoadOnStartup(1);                     // <load-on-startup>
        helloServlet.addMapping("/hello");                    // <url-pattern>

        // <session-config> -> <session-timeout> (in minutes)
        ctx.setSessionTimeout(30);
    }
}