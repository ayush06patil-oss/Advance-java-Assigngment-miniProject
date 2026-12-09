package com.college.sms.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "courses")
public class Course {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank @Column(nullable=false, unique=true, length=100)
    private String title;
    @Column(length=300) private String description;
    @ManyToMany(mappedBy="courses")
    private Set<Student> students = new HashSet<>();

    public Course() {}
    public Course(String title, String description){this.title=title;this.description=description;}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
    public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
    public Set<Student> getStudents(){return students;} public void setStudents(Set<Student> students){this.students=students;}
}
