package com.ecole.gestion.entity;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "courses") //nom de la table
@Data
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // bigint, PRI, auto_increment

    @Column(nullable = false)
    private String titre; // varchar, NO NULL, MUL

    @Column(columnDefinition = "TEXT")
    private String description; // text, YES NULL

    @Column(nullable = false)
    private String professeur; // varchar, NO NULL, MUL

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("course")
    private List<Enrollment> enrollments;

    // Colonnes de gestion de temps (Time-stamping)
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", insertable = false, updatable = false)
    private Date createdAt; // timestamp, DEFAULT_GENERATED

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "updated_at", insertable = false, updatable = false)
    private Date updatedAt; // timestamp, DEFAULT_GENERATED on update CURRENT_TIMESTAMP
}