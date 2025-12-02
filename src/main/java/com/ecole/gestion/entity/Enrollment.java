package com.ecole.gestion.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.Date;

@Entity
@Table(name = "enrollments")
@Data
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // bigint, PRI, auto_increment

    @Temporal(TemporalType.DATE)
    @Column(name = "date_inscription", nullable = false)
    private Date dateInscription; // date, NO NULL

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student; // bigint, NO NULL

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course; // bigint, NO NULL

    // Colonne de gestion de temps
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", insertable = false, updatable = false)
    private Date createdAt; // timestamp, DEFAULT_GENERATED

    // Constructeur pour s'assurer que dateInscription est définie
    public Enrollment() {
        if (this.dateInscription == null) {
            this.dateInscription = new Date();
        }
    }
}