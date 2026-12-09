package com.college.sms.repository;
import com.college.sms.model.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface StudentRepository extends JpaRepository<Student,Long> {
    List<Student> findByDepartment_NameIgnoreCase(String departmentName);
    Page<Student> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String name,String email,Pageable pageable);
    boolean existsByEmailAndIdNot(String email, Long id);
}
