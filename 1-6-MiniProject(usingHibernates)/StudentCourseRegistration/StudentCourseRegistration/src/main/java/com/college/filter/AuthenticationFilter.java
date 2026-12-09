package com.college.filter;
import jakarta.servlet.*;import jakarta.servlet.annotation.WebFilter;import jakarta.servlet.http.*;
import java.io.IOException;
@WebFilter(urlPatterns={"/courses","/my-courses","/admin/*"})
public class AuthenticationFilter implements Filter {
 public void doFilter(ServletRequest req,ServletResponse res,FilterChain chain)throws IOException,ServletException{
  HttpServletRequest request=(HttpServletRequest)req;HttpServletResponse response=(HttpServletResponse)res;
  HttpSession session=request.getSession(false);
  if(session==null||session.getAttribute("user")==null){response.sendRedirect(request.getContextPath()+"/login.jsp?message=Please+login+first");return;}
  String path=request.getRequestURI();
  com.college.model.Student user=(com.college.model.Student)session.getAttribute("user");
  if(path.contains("/admin/")&&!"ADMIN".equals(user.getRole())){response.sendError(403,"Admin access only");return;}
  if(!path.contains("/admin/")&&"ADMIN".equals(user.getRole())&&path.endsWith("/my-courses")){response.sendRedirect(request.getContextPath()+"/admin/dashboard");return;}
  chain.doFilter(req,res);
 }
}
