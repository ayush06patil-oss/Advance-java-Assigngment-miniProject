package com.college.sms.service;

import com.college.sms.model.*;
import com.college.sms.repository.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
public class StudentService {
    private final StudentRepository students;
    private final DepartmentRepository departments;
    private final CourseRepository courses;
    public StudentService(StudentRepository students, DepartmentRepository departments, CourseRepository courses) {
        this.students=students; this.departments=departments; this.courses=courses;
    }
    public Page<Student> search(String q, int page) {
        Pageable pageable=PageRequest.of(Math.max(page,0),8,Sort.by("id").descending());
        if(q==null || q.isBlank()) return students.findAll(pageable);
        return students.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(q,q,pageable);
    }
    public List<Department> allDepartments(){return departments.findAll(Sort.by("name"));}
    public List<Course> allCourses(){return courses.findAll(Sort.by("title"));}
    public Optional<Student> find(Long id){return students.findById(id);}
    @Transactional public Student save(Student s, Long departmentId, Long[] courseIds) {
        if(departmentId!=null) s.setDepartment(departments.findById(departmentId).orElse(null));
        else s.setDepartment(null);
        Set<Course> selected=new HashSet<>();
        if(courseIds!=null) for(Long id:courseIds) courses.findById(id).ifPresent(selected::add);
        s.setCourses(selected);
        return students.save(s);
    }
    public void delete(Long id){students.deleteById(id);}
    public long count(){return students.count();}
    public void addDepartment(Department d){departments.save(d);}
    public void addCourse(Course c){courses.save(c);}
    public void deleteDepartment(Long id){departments.deleteById(id);}
    public void deleteCourse(Long id){courses.deleteById(id);}
}
