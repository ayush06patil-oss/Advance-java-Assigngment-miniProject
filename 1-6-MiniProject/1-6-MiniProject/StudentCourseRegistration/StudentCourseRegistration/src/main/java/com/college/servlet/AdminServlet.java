package com.college.servlet;
import com.college.dao.*;import com.college.model.*;import jakarta.servlet.*;import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import java.io.IOException;import java.util.*;import java.util.stream.Collectors;
@WebServlet("/admin/dashboard") public class AdminServlet extends HttpServlet{
 protected void doGet(HttpServletRequest q,HttpServletResponse s)throws ServletException,IOException{
  try{
   List<Course> courses=new CourseDAO().findAll();
   List<RegistrationReport> reports=new RegistrationDAO().report();
   q.setAttribute("courses",courses);q.setAttribute("reports",reports);q.setAttribute("registrations",new RegistrationDAO().allRegistrations());
   q.setAttribute("courseCount",courses.size());q.setAttribute("studentCount",reports.stream().mapToInt(RegistrationReport::getRegisteredCount).sum());
   q.getRequestDispatcher("/admin/dashboard.jsp").forward(q,s);
  }catch(Exception e){throw new ServletException(e);}
 }
 protected void doPost(HttpServletRequest q,HttpServletResponse s)throws ServletException,IOException{
  String action=q.getParameter("action");
  try{
   CourseDAO dao=new CourseDAO();
   if("delete".equals(action)){dao.delete(Integer.parseInt(q.getParameter("id")));q.getSession().setAttribute("flash","Course deleted if it has no registrations.");}
   else{
    String name=q.getParameter("name"),instructor=q.getParameter("instructor");
    int duration=Integer.parseInt(q.getParameter("duration")),total=Integer.parseInt(q.getParameter("totalSeats")),id=q.getParameter("id")==null||q.getParameter("id").isBlank()?0:Integer.parseInt(q.getParameter("id"));
    if(name.isBlank()||instructor.isBlank()||duration<1||total<1)throw new IllegalArgumentException("Enter valid course details.");
    int available=total;
    if(id>0){Course old=dao.findById(id);if(old==null)throw new IllegalArgumentException("Course not found.");int used=old.getTotalSeats()-old.getAvailableSeats();if(total<used)throw new IllegalArgumentException("Total seats cannot be less than already registered students.");available=total-used;}
    dao.save(new Course(id,name.trim(),instructor.trim(),duration,total,available));q.getSession().setAttribute("flash","Course saved successfully.");
   }
   s.sendRedirect(q.getContextPath()+"/admin/dashboard");
  }catch(IllegalArgumentException e){q.getSession().setAttribute("flash",e.getMessage());s.sendRedirect(q.getContextPath()+"/admin/dashboard");}
  catch(Exception e){throw new ServletException(e);}
 }
}
