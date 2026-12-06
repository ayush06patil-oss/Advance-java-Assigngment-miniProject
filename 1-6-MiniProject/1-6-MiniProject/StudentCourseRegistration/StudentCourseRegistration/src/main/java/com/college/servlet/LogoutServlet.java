package com.college.servlet;
import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import java.io.IOException;
@WebServlet("/logout") public class LogoutServlet extends HttpServlet{
 protected void doGet(HttpServletRequest q,HttpServletResponse s)throws IOException{HttpSession session=q.getSession(false);if(session!=null)session.invalidate();s.sendRedirect(q.getContextPath()+"/login.jsp?message=You+have+logged+out");}
}
