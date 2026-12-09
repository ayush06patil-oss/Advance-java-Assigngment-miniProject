package com.college.dao;

import com.college.model.Course;
import com.college.model.Registration;
import com.college.model.RegistrationReport;
import com.college.model.Student;
import com.college.util.HibernateUtil;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RegistrationDAO {
    public String register(int studentId, int courseId) {
        return HibernateUtil.inTransactionResult(session -> {
            Long existing = session.createQuery(
                "SELECT COUNT(r.id) FROM Registration r WHERE r.student.id = :sid AND r.course.id = :cid",
                Long.class)
                .setParameter("sid", studentId)
                .setParameter("cid", courseId)
                .uniqueResult();
            if (existing != null && existing > 0) {
                session.getTransaction().rollback();
                return "You are already registered for this course.";
            }

            int changed = session.createMutationQuery(
                "UPDATE Course c SET c.availableSeats = c.availableSeats - 1 WHERE c.id = :cid AND c.availableSeats > 0")
                .setParameter("cid", courseId)
                .executeUpdate();
            if (changed == 0) {
                session.getTransaction().rollback();
                return "Sorry, no seats are available.";
            }

            Student studentRef = session.getReference(Student.class, studentId);
            Course courseRef = session.getReference(Course.class, courseId);
            session.persist(new Registration(studentRef, courseRef));
            return "Course registration successful!";
        });
    }

    public List<Course> myCourses(int studentId) {
        return HibernateUtil.withSession(session ->
            session.createQuery(
                "SELECT r.course FROM Registration r WHERE r.student.id = :sid ORDER BY r.registrationDate DESC",
                Course.class)
                .setParameter("sid", studentId)
                .list()
        );
    }

    public List<RegistrationReport> report() {
        return HibernateUtil.withSession(session ->
            session.createQuery(
                "SELECT new com.college.model.RegistrationReport(c.name, COUNT(r.id), c.availableSeats) " +
                "FROM Course c LEFT JOIN Registration r ON r.course = c " +
                "GROUP BY c.id, c.name, c.availableSeats ORDER BY COUNT(r.id) DESC",
                RegistrationReport.class)
                .list()
        );
    }

    public List<Map<String, String>> allRegistrations() {
        List<Map<String, String>> rows = new ArrayList<>();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        List<Object[]> results = HibernateUtil.withSession(session ->
            session.createQuery(
                "SELECT r.student.name, r.course.name, r.registrationDate " +
                "FROM Registration r ORDER BY r.registrationDate DESC",
                Object[].class)
                .list()
        );
        for (Object[] row : results) {
            Map<String, String> m = new HashMap<>();
            m.put("student", (String) row[0]);
            m.put("course", (String) row[1]);
            Timestamp ts = (Timestamp) row[2];
            m.put("date", ts != null ? dateFormat.format(ts) : "");
            rows.add(m);
        }
        return rows;
    }
}
