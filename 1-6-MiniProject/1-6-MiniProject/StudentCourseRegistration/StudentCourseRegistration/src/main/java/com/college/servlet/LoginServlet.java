package com.college.servlet;
import com.college.dao.StudentDAO;import com.college.model.Student;import com.college.util.PasswordUtil;
import jakarta.servlet.*;import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import java.io.IOException;
@WebServlet("/login")
public class LoginServlet extends HttpServlet{
 protected void doPost(HttpServletRequest q,HttpServletResponse s)throws IOException,ServletException{
  try{Student u=new StudentDAO().login(q.getParameter("email"),PasswordUtil.hash(q.getParameter("password")));
   if(u==null){q.setAttribute("error","Incorrect email or password.");q.getRequestDispatcher("/login.jsp").forward(q,s);return;}
   HttpSession session=q.getSession();session.setAttribute("user",u);session.setMaxInactiveInterval(30*60);
   s.sendRedirect("ADMIN".equals(u.getRole())?"admin/dashboard":"courses");
  }catch(Exception e){throw new ServletException("Login failed. Check database connection.",e);}
 }
}
