package com.college.dao;

import com.college.model.Course;
import com.college.util.HibernateUtil;
import java.util.List;

public class CourseDAO {
    public List<Course> findAll() {
        return HibernateUtil.withSession(session ->
            session.createQuery("FROM Course c ORDER BY c.name", Course.class).list()
        );
    }

    public void save(Course x) {
        HibernateUtil.inTransaction(session -> {
            if (x.getId() == 0) {
                session.persist(x);
            } else {
                session.merge(x);
            }
        });
    }

    public void delete(int id) {
        HibernateUtil.inTransaction(session -> {
            Long regCount = session.createQuery(
                "SELECT COUNT(r.id) FROM Registration r WHERE r.course.id = :id", Long.class)
                .setParameter("id", id)
                .uniqueResult();
            if (regCount == null || regCount == 0) {
                Course course = session.get(Course.class, id);
                if (course != null) {
                    session.remove(course);
                }
            }
        });
    }

    public Course findById(int id) {
        return HibernateUtil.withSession(session -> session.get(Course.class, id));
    }
}
