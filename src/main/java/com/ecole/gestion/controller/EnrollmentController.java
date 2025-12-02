package com.ecole.gestion.controller;

import com.ecole.gestion.entity.*;
import com.ecole.gestion.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentRepository enrollmentRepository;
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private CourseRepository courseRepository;

    // Inscrire un étudiant à un cours
    @PostMapping
    public ResponseEntity<?> enrollStudent(@RequestParam Long studentId, @RequestParam Long courseId) {
        // Vérification si l'étudiant existe
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // Vérification si le cours existe
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setDateInscription(new Date());

        Enrollment saved = enrollmentRepository.save(enrollment);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // Lister les cours auxquels un étudiant est inscrit
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Course>> getCoursesByStudent(@PathVariable Long studentId) {
        if (!studentRepository.existsById(studentId)) {
            return ResponseEntity.notFound().build();
        }
        List<Enrollment> enrollments = enrollmentRepository.findByStudentId(studentId);
        // On extrait la liste des cours depuis les inscriptions
        List<Course> courses = enrollments.stream()
                .map(Enrollment::getCourse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(courses);
    }

    // Lister les étudiants inscrits dans un cours
    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<Student>> getStudentsByCourse(@PathVariable Long courseId) {
        if (!courseRepository.existsById(courseId)) {
            return ResponseEntity.notFound().build();
        }
        List<Enrollment> enrollments = enrollmentRepository.findByCourseId(courseId);
        // On extrait la liste des étudiants
        List<Student> students = enrollments.stream()
                .map(Enrollment::getStudent)
                .collect(Collectors.toList());
        return ResponseEntity.ok(students);
    }
}