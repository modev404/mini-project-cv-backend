package com.cv.cvbackend.controller;

import com.cv.cvbackend.entity.CV;
import com.cv.cvbackend.entity.Langue;
import com.cv.cvbackend.repository.CVRepository;
import com.cv.cvbackend.repository.LangueRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/langues")
@CrossOrigin("*")
public class LangueController {

    private final LangueRepository langueRepository;
    private final CVRepository cvRepository;

    public LangueController(LangueRepository langueRepository, CVRepository cvRepository) {
        this.langueRepository = langueRepository;
        this.cvRepository = cvRepository;
    }

    // GET all langues
    @GetMapping
    public List<Langue> getAllLangues() {
        return langueRepository.findAll();
    }

    // GET langue by ID
    @GetMapping("/{id}")
    public ResponseEntity<Langue> getLangueById(@PathVariable Long id) {
        Optional<Langue> langue = langueRepository.findById(id);
        return langue.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // POST langue for a specific CV
    @PostMapping("/cv/{cvId}")
    public ResponseEntity<Langue> createLangue(@PathVariable Long cvId, @RequestBody Langue langue) {
        Optional<CV> cvOptional = cvRepository.findById(cvId);
        if (!cvOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        langue.setCv(cvOptional.get());
        Langue saved = langueRepository.save(langue);
        return ResponseEntity.ok(saved);
    }

    // PUT langue
    @PutMapping("/{id}")
    public ResponseEntity<Langue> updateLangue(@PathVariable Long id, @RequestBody Langue updatedLangue) {
        return langueRepository.findById(id).map(langue -> {
            langue.setNom(updatedLangue.getNom());
            langue.setNiveau(updatedLangue.getNiveau());
            Langue saved = langueRepository.save(langue);
            return ResponseEntity.ok(saved);
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE langue
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLangue(@PathVariable Long id) {
        if (langueRepository.existsById(id)) {
            langueRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    // GET langues by CV
    @GetMapping("/cv/{cvId}")
    public ResponseEntity<List<Langue>> getLanguesByCV(@PathVariable Long cvId) {
        Optional<CV> cvOptional = cvRepository.findById(cvId);
        if (!cvOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        List<Langue> langues = cvOptional.get().getLangues();
        return ResponseEntity.ok(langues);
    }
}
