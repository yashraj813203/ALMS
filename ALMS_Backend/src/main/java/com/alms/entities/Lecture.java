package com.alms.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "lectures")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Lecture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String videoUrl;
    private String duration; // e.g., "25:14"

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;
}
