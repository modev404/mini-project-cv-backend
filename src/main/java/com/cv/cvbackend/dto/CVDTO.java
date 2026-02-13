package com.cv.cvbackend.dto;

import com.cv.cvbackend.entity.Competence;
import com.cv.cvbackend.entity.Experience;
import com.cv.cvbackend.entity.Formation;
import com.cv.cvbackend.entity.Langue;

import java.time.LocalDate;
import java.util.List;

public class CVDTO {

    private String adresse;
    private LocalDate dateNaissance;
    private UserDTO user;
    private List<Formation> formations;
    private List<Experience> experiences;
    private List<Competence> competences;
    private List<Langue> langues;

    // getters et setters
    public UserDTO getUser() { return user; }
    public void setUser(UserDTO user) { this.user = user; }
    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public LocalDate getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(LocalDate dateNaissance) { this.dateNaissance = dateNaissance; }

    public List<Formation> getFormations() { return formations; }
    public void setFormations(List<Formation> formations) { this.formations = formations; }

    public List<Experience> getExperiences() { return experiences; }
    public void setExperiences(List<Experience> experiences) { this.experiences = experiences; }

    public List<Competence> getCompetences() { return competences; }
    public void setCompetences(List<Competence> competences) { this.competences = competences; }

    public List<Langue> getLangues() { return langues; }
    public void setLangues(List<Langue> langues) { this.langues = langues; }
}
