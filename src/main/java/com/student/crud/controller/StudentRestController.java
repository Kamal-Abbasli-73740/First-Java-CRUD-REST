package com.student.crud.controller;

import com.student.crud.model.Student;
import com.student.crud.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class StudentRestController {

    private final StudentRepository studentRepository;

    public StudentRestController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // 1. GET all students OR filter by name (?name=John)
    @GetMapping("/api/students")
    public ResponseEntity<List<Student>> getStudents(@RequestParam(required = false) String name) {
        if (name != null && !name.isBlank()) {
            return ResponseEntity.ok(studentRepository.findByNameContainingIgnoreCase(name));
        }
        return ResponseEntity.ok(studentRepository.findAll());
    }

    // 2. GET one student by ID (200 OK or 404 Not Found)
    @GetMapping("/api/students/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return studentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. POST create a new student (201 Created, or 400 Bad Request if invalid)
    @PostMapping("/api/students")
    public ResponseEntity<Student> createStudent(@Valid @RequestBody Student student) {
        student.setId(null);
        Student saved = studentRepository.save(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // 4. PUT update an existing student (200 OK, 404 Not Found, or 400 Bad Request)
    @PutMapping("/api/students/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @Valid @RequestBody Student updatedStudent) {
        return studentRepository.findById(id)
                .map(existing -> {
                    existing.setName(updatedStudent.getName());
                    existing.setEmail(updatedStudent.getEmail());
                    existing.setCourse(updatedStudent.getCourse());
                    return ResponseEntity.ok(studentRepository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. DELETE a student (204 No Content or 404 Not Found)
    @DeleteMapping("/api/students/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (!studentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        studentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // 6. GET application info
    @GetMapping("/api/info")
    public ResponseEntity<?> getAppInfo() {
        Map<String, String> info = new HashMap<>();
        info.put("studentId", "73740");
        info.put("applicationName", "First Java CRUD REST");
        info.put("version", "1.0.0");
        return ResponseEntity.ok(info);
    }

    // Clean 400 Bad Request JSON when validation fails
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidationErrors(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));
        return ResponseEntity.badRequest().body(errors);
    }
}