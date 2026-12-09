package com.college.examples.section7;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import com.college.model.Student;

public class JPADemo {
    public static void main(String[] args) {
        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("studentPU");

        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            Student student = new Student(
                    "JPA Student",
                    "jpa" + System.currentTimeMillis() + "@college.edu");

            em.persist(student);
            em.getTransaction().commit();

            System.out.println("Student inserted using JPA: " + student);
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}
