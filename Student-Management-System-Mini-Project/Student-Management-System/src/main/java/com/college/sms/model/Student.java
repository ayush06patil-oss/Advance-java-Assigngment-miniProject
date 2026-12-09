package com.college.sms.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="students")
public class Student {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @NotBlank @Column(nullable=false, length=100)
    private String name;
    @Email @NotBlank @Column(nullable=false, unique=true, length=120)
    private String email;
    @NotBlank @Column(length=20)
    private String phone;
    @DecimalMin("0.0") @DecimalMax("10.0")
    private Double cgpa;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="department_id")
    private Department department;
    @ManyToMany
    @JoinTable(name="student_courses",
      joinColumns=@JoinColumn(name="student_id"),
      inverseJoinColumns=@JoinColumn(name="course_id"))
    private Set<Course> courses = new HashSet<>();

    public Student() {}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
    public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
    public String getPhone(){return phone;} public void setPhone(String phone){this.phone=phone;}
    public Double getCgpa(){return cgpa;} public void setCgpa(Double cgpa){this.cgpa=cgpa;}
    public Department getDepartment(){return department;} public void setDepartment(Department department){this.department=department;}
    public Set<Course> getCourses(){return courses;} public void setCourses(Set<Course> courses){this.courses=courses;}
}
