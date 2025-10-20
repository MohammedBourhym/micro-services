package org.example.conferenceservice.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.example.conferenceservice.enums.Type;

import java.time.LocalDate;
import java.util.List;


@Entity
@Builder
@NoArgsConstructor @AllArgsConstructor

public class Conference {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Enumerated(EnumType.STRING)
    private Type type;

    private LocalDate date;

    private int duration;

    private int numberOfRegistrants;

    private double score;

    @OneToMany(mappedBy = "conference", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Review> reviews;





}
