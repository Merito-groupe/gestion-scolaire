package com.ecole.gestion.repository;

import com.ecole.gestion.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> { }