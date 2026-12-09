package com.college.examples.section2;

import com.college.util.HibernateUtil;

public class ConfigurationDemo {
    public static void main(String[] args) {
        System.out.println("Loading Hibernate configuration...");
        System.out.println("SessionFactory created: "
                + !HibernateUtil.getSessionFactory().isClosed());
        HibernateUtil.shutdown();
        System.out.println("SessionFactory closed.");
    }
}
