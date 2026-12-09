package com.college.springdata;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.college.model.Student;

@Component
public class SpringDataRunner implements CommandLineRunner {
    private final StudentRepository studentRepo;
    private final CourseRepository courseRepo;

    public SpringDataRunner(StudentRepository studentRepo,
                            CourseRepository courseRepo) {
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
    }

    @Override
    public void run(String... args) {
        Student student = new Student(
                "Spring Data Student",
                "springdata" + System.currentTimeMillis() + "@college.edu");

        studentRepo.save(student);

        System.out.println("\nStudent saved using StudentRepository:");
        System.out.println(studentRepo.findStudentByEmail(student.getEmail()));

        System.out.println("\nCourses with available seats:");
        courseRepo.findByAvailableSeatsGreaterThan(0)
                .forEach(System.out::println);
    }
}
