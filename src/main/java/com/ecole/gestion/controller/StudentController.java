package com.ecole.gestion.controller;

import com.ecole.gestion.entity.Student;
import com.ecole.gestion.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    // Lister les étudiants
    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Ajouter un étudiant
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        Student savedStudent = studentRepository.save(student);
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED); // Retourne 201
    }

    // Modifier un étudiant
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found")); // Géré plus tard par ExceptionHandler

        student.setNom(studentDetails.getNom());
        student.setEmail(studentDetails.getEmail());
        student.setTelephone(studentDetails.getTelephone());

        return ResponseEntity.ok(studentRepository.save(student)); // Retourne 200
    }

    // Supprimer un étudiant
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (!studentRepository.existsById(id)) {
            return ResponseEntity.notFound().build(); // Retourne 404
        }
        studentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}