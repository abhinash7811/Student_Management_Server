package com.demo.studentmanagement.repository;

import com.demo.studentmanagement.model.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // SEARCH BY NAME OR DEPARTMENT
    Page<Student> findByNameContainingIgnoreCaseOrDepartmentContainingIgnoreCase(
        String name, String department, Pageable pageable);

    // GET ALL WITH PAGINATION
    Page<Student> findAll(Pageable pageable);
} 