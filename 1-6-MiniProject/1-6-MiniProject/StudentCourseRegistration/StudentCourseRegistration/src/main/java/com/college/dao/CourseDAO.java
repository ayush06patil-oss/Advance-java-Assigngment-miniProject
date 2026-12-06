package com.college.dao;
import com.college.model.Course;
import com.college.util.DBConnection;
import java.sql.*;
import java.util.*;

public class CourseDAO {
    private Course map(ResultSet r)throws SQLException{return new Course(r.getInt("id"),r.getString("name"),r.getString("instructor"),r.getInt("duration"),r.getInt("total_seats"),r.getInt("available_seats"));}
    public List<Course> findAll() throws SQLException {
        List<Course> list=new ArrayList<>();
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT * FROM courses ORDER BY name");ResultSet r=p.executeQuery()){while(r.next())list.add(map(r));}
        return list;
    }
    public void save(Course x)throws SQLException{
        String sql=x.getId()==0?"INSERT INTO courses(name,instructor,duration,total_seats,available_seats) VALUES(?,?,?,?,?)":"UPDATE courses SET name=?,instructor=?,duration=?,total_seats=?,available_seats=? WHERE id=?";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,x.getName());p.setString(2,x.getInstructor());p.setInt(3,x.getDuration());p.setInt(4,x.getTotalSeats());p.setInt(5,x.getAvailableSeats());
            if(x.getId()!=0)p.setInt(6,x.getId());p.executeUpdate();
        }
    }
    public void delete(int id)throws SQLException{
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM courses WHERE id=? AND id NOT IN (SELECT course_id FROM registrations)")){p.setInt(1,id);p.executeUpdate();}
    }
    public Course findById(int id)throws SQLException{
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT * FROM courses WHERE id=?")){p.setInt(1,id);try(ResultSet r=p.executeQuery()){return r.next()?map(r):null;}}
    }
}
