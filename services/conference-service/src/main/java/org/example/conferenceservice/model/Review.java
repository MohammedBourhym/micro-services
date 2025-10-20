package org.example.conferenceservice.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Builder
@AllArgsConstructor @NoArgsConstructor

public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private String text;

    @Max(message = "Stars cannot be more than 5", value = 5)
    @Min(message = "Stars cannot be less than 1", value = 1)
    private int stars;

    @ManyToOne
    @JoinColumn(name = "conference_id")
    private Conference conference;

}
