package com.student.crud.controller;

import com.student.crud.repository.StudentRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class StudentStatisticsController {

    private final StudentRepository studentRepository;

    public StudentStatisticsController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // GET /api/students/statistics -> total count is computed from the database
    @GetMapping("/api/students/statistics")
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalCustomers", studentRepository.count());
        stats.put("contributorStudentId", "74025");
        return stats;
    }
}
