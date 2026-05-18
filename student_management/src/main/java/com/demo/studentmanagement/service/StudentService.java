package com.demo.studentmanagement.service;

import com.demo.studentmanagement.model.Student;
import com.demo.studentmanagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // GET ALL STUDENTS
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // GET ALL WITH PAGINATION
    public Page<Student> getAllStudentsPaginated(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        return studentRepository.findAll(pageable);
    }

    // SEARCH WITH PAGINATION
    public Page<Student> searchStudents(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        return studentRepository
            .findByNameContainingIgnoreCaseOrDepartmentContainingIgnoreCase(
                keyword, keyword, pageable);
    }

    // GET STUDENT BY ID
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    // ADD NEW STUDENT
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // UPDATE STUDENT
    public Student updateStudent(Long id, Student studentDetails) {
        Student student = studentRepository.findById(id).orElseThrow();
        student.setName(studentDetails.getName());
        student.setEmail(studentDetails.getEmail());
        student.setAge(studentDetails.getAge());
        student.setDepartment(studentDetails.getDepartment());
        return studentRepository.save(student);
    }

    // DELETE STUDENT
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    // GET TOTAL COUNT
    public long getTotalStudents() {
        return studentRepository.count();
    }
}