package com.college.examples.section5;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.college.model.Course;
import com.college.util.HibernateUtil;

public class HQLDemo {
    public static void main(String[] args) {
        SessionFactory factory = HibernateUtil.getSessionFactory();

        try (Session session = factory.openSession()) {
            Transaction tx = session.beginTransaction();

            // Add sample courses so the SELECT query has data to display.
            session.persist(new Course("Java Programming", 20));
            session.persist(new Course("Database Management", 0));
            session.persist(new Course("Computer Networks", 12));

            tx.commit();

            // Select all courses.
            Query<Course> allQuery =
                    session.createQuery("FROM Course", Course.class);
            List<Course> allCourses = allQuery.list();

            System.out.println("\nAll courses:");
            allCourses.forEach(System.out::println);

            // Select courses with available seats > 0.
            Query<Course> availableQuery = session.createQuery(
                    "FROM Course c WHERE c.availableSeats > :seats",
                    Course.class);
            availableQuery.setParameter("seats", 0);

            System.out.println("\nCourses with available seats:");
            availableQuery.list().forEach(System.out::println);

            // Update one course by ID (uses the first course in this run).
            Course firstCourse = allCourses.get(0);
            Transaction updateTx = session.beginTransaction();

            Query<?> updateQuery = session.createQuery(
                    "UPDATE Course SET availableSeats = availableSeats - 1 WHERE id = :id");
            updateQuery.setParameter("id", firstCourse.getId());
            int updatedRows = updateQuery.executeUpdate();

            updateTx.commit();
            System.out.println("\nRows updated: " + updatedRows);
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
