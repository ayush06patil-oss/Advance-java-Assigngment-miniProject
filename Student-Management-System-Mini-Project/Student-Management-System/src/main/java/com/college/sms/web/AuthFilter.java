package com.college.sms.web;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import org.springframework.stereotype.Component;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE + 10)
public class AuthFilter implements Filter {
    @Override public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
      throws IOException, ServletException {
        HttpServletRequest req=(HttpServletRequest)request;
        HttpServletResponse res=(HttpServletResponse)response;
        String path=req.getRequestURI().substring(req.getContextPath().length());
        if(path.startsWith("/css/") || path.equals("/login") || path.equals("/logout") || path.equals("/error")) {
            chain.doFilter(request,response); return;
        }
        if(req.getSession(false)==null || req.getSession(false).getAttribute("loggedInUser")==null) {
            res.sendRedirect(req.getContextPath()+"/login"); return;
        }
        chain.doFilter(request,response);
    }
}
