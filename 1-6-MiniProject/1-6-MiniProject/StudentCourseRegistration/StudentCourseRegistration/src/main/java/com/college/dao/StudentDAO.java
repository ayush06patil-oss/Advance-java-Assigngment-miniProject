package com.college.dao;
import com.college.model.Student;
import com.college.util.DBConnection;
import java.sql.*;

public class StudentDAO {
    public boolean register(Student s) throws SQLException {
        String sql="INSERT INTO students(name,email,password,mobile,role) VALUES(?,?,?,?, 'STUDENT')";
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,s.getName());p.setString(2,s.getEmail());p.setString(3,s.getPassword());p.setString(4,s.getMobile());
            return p.executeUpdate()==1;
        }
    }
    public Student login(String email,String password) throws SQLException {
        String sql="SELECT id,name,email,mobile,role FROM students WHERE email=? AND password=?";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,email);p.setString(2,password);
            try(ResultSet r=p.executeQuery()){if(r.next()) return new Student(r.getInt("id"),r.getString("name"),r.getString("email"),r.getString("mobile"),r.getString("role"));}
        } return null;
    }
    public boolean emailExists(String email) throws SQLException {
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT id FROM students WHERE email=?")){
            p.setString(1,email);try(ResultSet r=p.executeQuery()){return r.next();}
        }
    }
}
