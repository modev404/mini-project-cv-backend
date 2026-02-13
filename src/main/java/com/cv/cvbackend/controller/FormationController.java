package com.cv.cvbackend.controller;

import com.cv.cvbackend.entity.CV;
import com.cv.cvbackend.entity.Formation;
import com.cv.cvbackend.repository.CVRepository;
import com.cv.cvbackend.repository.FormationRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/formations")
@CrossOrigin("*")
public class FormationController {

    private final FormationRepository formationRepository;
    private final CVRepository cvRepository;

    public FormationController(FormationRepository formationRepository, CVRepository cvRepository) {
        this.formationRepository = formationRepository;
        this.cvRepository = cvRepository;
    }

    // GET all formations
    @GetMapping
    public List<Formation> getAllFormations() {
        return formationRepository.findAll();
    }

    // GET formation by ID
    @GetMapping("/{id}")
    public ResponseEntity<Formation> getFormationById(@PathVariable Long id) {
        Optional<Formation> formation = formationRepository.findById(id);
        return formation.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // POST formation for a specific CV
    @PostMapping("/cv/{cvId}")
    public ResponseEntity<Formation> createFormation(@PathVariable Long cvId, @RequestBody Formation formation) {
        Optional<CV> cvOptional = cvRepository.findById(cvId);
        if (!cvOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        formation.setCv(cvOptional.get());
        Formation saved = formationRepository.save(formation);
        return ResponseEntity.ok(saved);
    }

    // PUT formation
    @PutMapping("/{id}")
    public ResponseEntity<Formation> updateFormation(@PathVariable Long id, @RequestBody Formation updatedFormation) {
        return formationRepository.findById(id).map(formation -> {
            formation.setDiplome(updatedFormation.getDiplome());
            formation.setEtablissement(updatedFormation.getEtablissement());
            formation.setDateDebut(updatedFormation.getDateDebut());
            formation.setDateFin(updatedFormation.getDateFin());
            formation.setDescription(updatedFormation.getDescription());
            Formation saved = formationRepository.save(formation);
            return ResponseEntity.ok(saved);
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE formation
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFormation(@PathVariable Long id) {
        if (formationRepository.existsById(id)) {
            formationRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    // GET formations by CV
    @GetMapping("/cv/{cvId}")
    public ResponseEntity<List<Formation>> getFormationsByCV(@PathVariable Long cvId) {
        Optional<CV> cvOptional = cvRepository.findById(cvId);
        if (!cvOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        List<Formation> formations = cvOptional.get().getFormations();
        return ResponseEntity.ok(formations);
    }
}
