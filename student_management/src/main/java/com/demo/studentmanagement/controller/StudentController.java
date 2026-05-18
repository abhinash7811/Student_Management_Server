package com.demo.studentmanagement.controller;

import com.demo.studentmanagement.model.Student;
import com.demo.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // GET ALL STUDENTS
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // GET ALL WITH PAGINATION
    @GetMapping("/paginated")
    public Map<String, Object> getAllPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Page<Student> pageData = studentService.getAllStudentsPaginated(page, size);
        Map<String, Object> response = new HashMap<>();
        response.put("students", pageData.getContent());
        response.put("totalPages", pageData.getTotalPages());
        response.put("totalStudents", pageData.getTotalElements());
        response.put("currentPage", pageData.getNumber());
        return response;
    }

    // SEARCH WITH PAGINATION
    @GetMapping("/search")
    public Map<String, Object> searchStudents(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Page<Student> pageData = studentService.searchStudents(keyword, page, size);
        Map<String, Object> response = new HashMap<>();
        response.put("students", pageData.getContent());
        response.put("totalPages", pageData.getTotalPages());
        response.put("totalStudents", pageData.getTotalElements());
        response.put("currentPage", pageData.getNumber());
        return response;
    }

    // GET STUDENT BY ID
    @GetMapping("/{id}")
    public Optional<Student> getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    // ADD NEW STUDENT
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    // UPDATE STUDENT
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }

    // DELETE STUDENT
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }

    // GET STATS
    @GetMapping("/stats")
    public Map<String, Object> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalStudents", studentService.getTotalStudents());
        return stats;
    }
}