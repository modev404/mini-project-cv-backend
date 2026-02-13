package com.cv.cvbackend.controller;

import com.cv.cvbackend.entity.CV;
import com.cv.cvbackend.entity.Experience;
import com.cv.cvbackend.repository.CVRepository;
import com.cv.cvbackend.repository.ExperienceRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/experiences")
@CrossOrigin("*")
public class ExperienceController {

    private final ExperienceRepository experienceRepository;
    private final CVRepository cvRepository;

    public ExperienceController(ExperienceRepository experienceRepository, CVRepository cvRepository) {
        this.experienceRepository = experienceRepository;
        this.cvRepository = cvRepository;
    }

    // GET all experiences
    @GetMapping
    public List<Experience> getAllExperiences() {
        return experienceRepository.findAll();
    }

    // GET experience by ID
    @GetMapping("/{id}")
    public ResponseEntity<Experience> getExperienceById(@PathVariable Long id) {
        Optional<Experience> exp = experienceRepository.findById(id);
        return exp.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // POST experience for a specific CV
    @PostMapping("/cv/{cvId}")
    public ResponseEntity<Experience> createExperience(@PathVariable Long cvId, @RequestBody Experience experience) {
        Optional<CV> cvOptional = cvRepository.findById(cvId);
        if (!cvOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        experience.setCv(cvOptional.get());
        Experience saved = experienceRepository.save(experience);
        return ResponseEntity.ok(saved);
    }

    // PUT experience
    @PutMapping("/{id}")
    public ResponseEntity<Experience> updateExperience(@PathVariable Long id, @RequestBody Experience updatedExperience) {
        return experienceRepository.findById(id).map(exp -> {
            exp.setPoste(updatedExperience.getPoste());
            exp.setEntreprise(updatedExperience.getEntreprise());
            exp.setDateDebut(updatedExperience.getDateDebut());
            exp.setDateFin(updatedExperience.getDateFin());
            exp.setMissions(updatedExperience.getMissions());
            Experience saved = experienceRepository.save(exp);
            return ResponseEntity.ok(saved);
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE experience
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExperience(@PathVariable Long id) {
        if (experienceRepository.existsById(id)) {
            experienceRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    // GET experiences by CV
    @GetMapping("/cv/{cvId}")
    public ResponseEntity<List<Experience>> getExperiencesByCV(@PathVariable Long cvId) {
        Optional<CV> cvOptional = cvRepository.findById(cvId);
        if (!cvOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        List<Experience> experiences = cvOptional.get().getExperiences();
        return ResponseEntity.ok(experiences);
    }
}
