package com.cv.cvbackend.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CV {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String adresse;
    private LocalDate dateNaissance;
    private String photo; // chemin ou URL

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonBackReference
    private User user;

    @OneToMany(mappedBy = "cv", cascade = CascadeType.ALL)
    private List<Formation> formations;

    @OneToMany(mappedBy = "cv", cascade = CascadeType.ALL)
    private List<Experience> experiences;

    @OneToMany(mappedBy = "cv", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Competence> competences;

    @OneToMany(mappedBy = "cv", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Langue> langues;

}
