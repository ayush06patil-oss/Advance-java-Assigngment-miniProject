package com.college.servlet;
import com.college.dao.CourseDAO;import com.college.dao.RegistrationDAO;import com.college.model.*;import jakarta.servlet.*;import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;
import java.io.IOException;import java.util.*;import java.util.stream.Collectors;
@WebServlet("/courses")
public class CourseServlet extends HttpServlet{
 protected void doGet(HttpServletRequest q,HttpServletResponse s)throws ServletException,IOException{
  try{
   List<Course> courses=new CourseDAO().findAll();
   String search=q.getParameter("search");if(search!=null&&!search.isBlank())courses=courses.stream().filter(c->c.getName().toLowerCase().contains(search.toLowerCase())||c.getInstructor().toLowerCase().contains(search.toLowerCase())).collect(Collectors.toList());
   String sort=q.getParameter("sort");if("duration".equals(sort))courses.sort(Comparator.comparingInt(Course::getDuration));else courses.sort(Comparator.comparing(Course::getName,String.CASE_INSENSITIVE_ORDER));
   q.setAttribute("courses",courses);q.getRequestDispatcher("/courses.jsp").forward(q,s);
  }catch(Exception e){throw new ServletException(e);}
 }
 protected void doPost(HttpServletRequest q,HttpServletResponse s)throws ServletException,IOException{
  try{Student user=(Student)q.getSession().getAttribute("user");String msg=new RegistrationDAO().register(user.getId(),Integer.parseInt(q.getParameter("courseId")));q.getSession().setAttribute("flash",msg);s.sendRedirect("courses");}
  catch(Exception e){throw new ServletException(e);}
 }
}
