package com.ecole.gestion.repository;

import com.ecole.gestion.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    // Pour lister les cours d'un étudiant (recherche par l'ID de l'étudiant)
    List<Enrollment> findByStudentId(Long studentId);

    // Pour lister les étudiants d'un cours (recherche par l'ID du cours)
    List<Enrollment> findByCourseId(Long courseId);
}