package com.cv.cvbackend.controller;

import com.cv.cvbackend.entity.CV;
import com.cv.cvbackend.entity.Competence;
import com.cv.cvbackend.repository.CVRepository;
import com.cv.cvbackend.repository.CompetenceRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/competences")
@CrossOrigin("*")
public class CompetenceController {

    private final CompetenceRepository competenceRepository;
    private final CVRepository cvRepository;

    public CompetenceController(CompetenceRepository competenceRepository, CVRepository cvRepository) {
        this.competenceRepository = competenceRepository;
        this.cvRepository = cvRepository;
    }

    // GET all competences
    @GetMapping
    public List<Competence> getAllCompetences() {
        return competenceRepository.findAll();
    }

    // GET competence by ID
    @GetMapping("/{id}")
    public ResponseEntity<Competence> getCompetenceById(@PathVariable Long id) {
        Optional<Competence> competence = competenceRepository.findById(id);
        return competence.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // POST competence for a specific CV
    @PostMapping("/cv/{cvId}")
    public ResponseEntity<Competence> createCompetence(@PathVariable Long cvId, @RequestBody Competence competence) {
        Optional<CV> cvOptional = cvRepository.findById(cvId);
        if (!cvOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        competence.setCv(cvOptional.get());
        Competence saved = competenceRepository.save(competence);
        return ResponseEntity.ok(saved);
    }

    // PUT competence
    @PutMapping("/{id}")
    public ResponseEntity<Competence> updateCompetence(@PathVariable Long id, @RequestBody Competence updatedCompetence) {
        return competenceRepository.findById(id).map(comp -> {
            comp.setNom(updatedCompetence.getNom());
            comp.setNiveau(updatedCompetence.getNiveau());
            Competence saved = competenceRepository.save(comp);
            return ResponseEntity.ok(saved);
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE competence
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompetence(@PathVariable Long id) {
        if (competenceRepository.existsById(id)) {
            competenceRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    // GET competences by CV
    @GetMapping("/cv/{cvId}")
    public ResponseEntity<List<Competence>> getCompetencesByCV(@PathVariable Long cvId) {
        Optional<CV> cvOptional = cvRepository.findById(cvId);
        if (!cvOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        List<Competence> competences = cvOptional.get().getCompetences();
        return ResponseEntity.ok(competences);
    }
}
