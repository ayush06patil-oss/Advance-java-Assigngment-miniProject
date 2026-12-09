package com.college.dao;

import com.college.model.Student;
import com.college.util.HibernateUtil;

public class StudentDAO {
    public boolean register(Student s) {
        if (s.getRole() == null || s.getRole().isBlank()) {
            s.setRole("STUDENT");
        }
        HibernateUtil.inTransaction(session -> session.persist(s));
        return true;
    }

    public Student login(String email, String password) {
        return HibernateUtil.withSession(session ->
            session.createQuery(
                "SELECT new com.college.model.Student(s.id, s.name, s.email, s.mobile, s.role) " +
                "FROM Student s WHERE s.email = :email AND s.password = :password",
                Student.class)
                .setParameter("email", email)
                .setParameter("password", password)
                .uniqueResult()
        );
    }

    public boolean emailExists(String email) {
        return HibernateUtil.withSession(session -> {
            Long count = session.createQuery(
                "SELECT COUNT(s.id) FROM Student s WHERE s.email = :email", Long.class)
                .setParameter("email", email)
                .uniqueResult();
            return count != null && count > 0;
        });
    }
}
