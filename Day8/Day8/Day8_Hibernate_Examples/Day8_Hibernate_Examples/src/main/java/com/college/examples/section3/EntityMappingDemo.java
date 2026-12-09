package com.college.examples.section3;

import com.college.model.Student;

public class EntityMappingDemo {
    public static void main(String[] args) {
        Student student = new Student("Aarav", "aarav@example.com");

        System.out.println("Example of an entity object:");
        System.out.println(student);
        System.out.println("The @Entity, @Table, @Id and @Column annotations map this class to a table.");
    }
}
