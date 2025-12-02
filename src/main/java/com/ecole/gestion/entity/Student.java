package com.ecole.gestion.entity;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "students") // <-- AJOUTER CECI si le nom de table est "students"
@Data
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // bigint, PRI, auto_increment

    @Column(nullable = false)
    private String nom; // varchar, NO NULL

    @Column(nullable = false, unique = true)
    private String email; // varchar, NO NULL, UNI

    private String telephone; // varchar, YES NULL

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("student")
    private List<Enrollment> enrollments;

    // Colonnes de gestion de temps
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", insertable = false, updatable = false)
    private Date createdAt;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "updated_at", insertable = false, updatable = false)
    private Date updatedAt;
}