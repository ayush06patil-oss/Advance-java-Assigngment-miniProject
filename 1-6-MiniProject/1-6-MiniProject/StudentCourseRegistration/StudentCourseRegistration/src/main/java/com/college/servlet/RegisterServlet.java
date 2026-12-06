package com.college.servlet;
import com.college.dao.StudentDAO;import com.college.model.Student;import com.college.util.PasswordUtil;
import jakarta.servlet.*;import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import java.io.IOException;
@WebServlet("/register")
public class RegisterServlet extends HttpServlet{
 protected void doPost(HttpServletRequest q,HttpServletResponse s)throws IOException,ServletException{
  String name=q.getParameter("name"),email=q.getParameter("email"),password=q.getParameter("password"),mobile=q.getParameter("mobile");
  try{
   if(name==null||name.isBlank()||email==null||!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")||password==null||password.length()<6||mobile==null||!mobile.matches("[0-9]{10}"))throw new IllegalArgumentException("Enter valid details. Password must be at least 6 characters and mobile must be 10 digits.");
   StudentDAO dao=new StudentDAO();if(dao.emailExists(email))throw new IllegalArgumentException("This email is already registered.");
   Student st=new Student();st.setName(name.trim());st.setEmail(email.trim());st.setPassword(PasswordUtil.hash(password));st.setMobile(mobile);
   dao.register(st);s.sendRedirect("login.jsp?message=Account+created.+Please+login");
  }catch(IllegalArgumentException e){q.setAttribute("error",e.getMessage());q.getRequestDispatcher("/register.jsp").forward(q,s);}
  catch(Exception e){throw new ServletException("Unable to register student.",e);}
 }
}
