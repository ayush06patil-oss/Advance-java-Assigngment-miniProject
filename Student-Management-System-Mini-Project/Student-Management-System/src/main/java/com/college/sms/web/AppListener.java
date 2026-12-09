package com.college.sms.web;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.stereotype.Component;

@Component
public class AppListener implements ServletContextListener, HttpSessionListener {
    @Override public void contextInitialized(ServletContextEvent event) {
        event.getServletContext().setAttribute("applicationName","Student Management System");
        event.getServletContext().setAttribute("visitCount",0);
    }
    @Override public void sessionCreated(HttpSessionEvent event) {
        ServletContext context=event.getSession().getServletContext();
        synchronized(context) {
            Integer count=(Integer)context.getAttribute("visitCount");
            context.setAttribute("visitCount",count==null?1:count+1);
        }
    }
}
