package com.college.examples.section6;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.college.model.Student;
import com.college.util.HibernateUtil;

public class TransactionDemo {

    public static void main(String[] args) {

        Session session = null;
        Transaction tx = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();

            tx = session.beginTransaction();

            Student student = new Student(
                "Alice",
                "alice" + System.currentTimeMillis() + "@college.edu"
            );

            session.persist(student);

            tx.commit();

            System.out.println("Transaction started.");
            System.out.println("Student saved successfully.");
            System.out.println("Transaction committed.");

        } catch (Exception e) {

            System.out.println("Transaction failed.");

            if (tx != null && tx.isActive()) {
                try {
                    tx.rollback();
                    System.out.println("Transaction rolled back.");
                } catch (Exception rollbackError) {
                    System.out.println("Rollback failed: "
                            + rollbackError.getMessage());
                }
            }

            e.printStackTrace();

        } finally {

            if (session != null && session.isOpen()) {
                session.close();
            }

            HibernateUtil.shutdown();
        }
    }
}