package com.college.dao;
import com.college.model.Course;
import com.college.model.RegistrationReport;
import com.college.util.DBConnection;
import java.sql.*;
import java.util.*;

public class RegistrationDAO {
    public String register(int studentId,int courseId)throws SQLException{
        String result="Registration could not be completed.";
        try(Connection c=DBConnection.getConnection()){
            c.setAutoCommit(false);
            try{
                try(PreparedStatement check=c.prepareStatement("SELECT id FROM registrations WHERE student_id=? AND course_id=?")){
                    check.setInt(1,studentId);check.setInt(2,courseId);
                    try(ResultSet r=check.executeQuery()){if(r.next()){c.rollback();return "You are already registered for this course.";}}
                }
                int changed;
                try(PreparedStatement seat=c.prepareStatement("UPDATE courses SET available_seats=available_seats-1 WHERE id=? AND available_seats>0")){
                    seat.setInt(1,courseId);changed=seat.executeUpdate();
                }
                if(changed==0){c.rollback();return "Sorry, no seats are available.";}
                try(PreparedStatement insert=c.prepareStatement("INSERT INTO registrations(student_id,course_id) VALUES(?,?)")){
                    insert.setInt(1,studentId);insert.setInt(2,courseId);insert.executeUpdate();
                }
                c.commit();result="Course registration successful!";
            }catch(SQLException e){c.rollback();throw e;}finally{c.setAutoCommit(true);}
        }return result;
    }
    public List<Course> myCourses(int studentId)throws SQLException{
        List<Course> list=new ArrayList<>();
        String sql="SELECT c.* FROM courses c JOIN registrations r ON c.id=r.course_id WHERE r.student_id=? ORDER BY r.registration_date DESC";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)){p.setInt(1,studentId);try(ResultSet r=p.executeQuery()){while(r.next())list.add(new Course(r.getInt("id"),r.getString("name"),r.getString("instructor"),r.getInt("duration"),r.getInt("total_seats"),r.getInt("available_seats")));}}
        return list;
    }
    public List<RegistrationReport> report()throws SQLException{
        List<RegistrationReport> list=new ArrayList<>();
        String sql="SELECT c.name,COUNT(r.id) AS total,c.available_seats FROM courses c LEFT JOIN registrations r ON c.id=r.course_id GROUP BY c.id,c.name,c.available_seats ORDER BY total DESC";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(sql);ResultSet r=p.executeQuery()){while(r.next())list.add(new RegistrationReport(r.getString("name"),r.getInt("total"),r.getInt("available_seats")));}
        return list;
    }
    public List<Map<String,String>> allRegistrations()throws SQLException{
        List<Map<String,String>> rows=new ArrayList<>();
        String sql="SELECT s.name AS student,c.name AS course,r.registration_date FROM registrations r JOIN students s ON s.id=r.student_id JOIN courses c ON c.id=r.course_id ORDER BY r.registration_date DESC";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(sql);ResultSet r=p.executeQuery()){while(r.next()){Map<String,String> m=new HashMap<>();m.put("student",r.getString("student"));m.put("course",r.getString("course"));m.put("date",r.getString("registration_date"));rows.add(m);}}
        return rows;
    }
}
