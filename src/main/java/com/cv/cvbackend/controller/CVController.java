package com.cv.cvbackend.controller;

import com.cv.cvbackend.dto.CVDTO;
import com.cv.cvbackend.entity.CV;
import com.cv.cvbackend.entity.User;
import com.cv.cvbackend.repository.CVRepository;
import com.cv.cvbackend.repository.UserRepository;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/cvs")
@CrossOrigin("*")
public class CVController {

    private final CVRepository cvRepository;
    private final UserRepository userRepository;

    public CVController(CVRepository cvRepository, UserRepository userRepository) {
        this.cvRepository = cvRepository;
        this.userRepository = userRepository;
    }

    @PostMapping(
            value = "/user",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<CV> createCV(
            @RequestPart("cv") CVDTO cvDTO,
            @RequestPart(value = "photo", required = false) MultipartFile photo
    ) {

        // Vérifier si l'utilisateur existe par email
        User user = userRepository.findByEmail(cvDTO.getUser().getEmail())
                .orElseGet(() -> {
                    // Si pas trouvé, créer un nouvel utilisateur
                    User newUser = new User();
                    newUser.setNom(cvDTO.getUser().getNom());
                    newUser.setPrenom(cvDTO.getUser().getPrenom());
                    newUser.setEmail(cvDTO.getUser().getEmail());
                    return userRepository.save(newUser);
                });

        // Créer le CV
        CV cv = new CV();
        cv.setAdresse(cvDTO.getAdresse());
        cv.setDateNaissance(cvDTO.getDateNaissance());
        cv.setUser(user);

        // Lier les listes imbriquées
        if (cvDTO.getFormations() != null) {
            cvDTO.getFormations().forEach(f -> f.setCv(cv));
            cv.setFormations(cvDTO.getFormations());
        }

        if (cvDTO.getExperiences() != null) {
            cvDTO.getExperiences().forEach(e -> e.setCv(cv));
            cv.setExperiences(cvDTO.getExperiences());
        }

        if (cvDTO.getCompetences() != null) {
            cvDTO.getCompetences().forEach(c -> c.setCv(cv));
            cv.setCompetences(cvDTO.getCompetences());
        }

        if (cvDTO.getLangues() != null) {
            cvDTO.getLangues().forEach(l -> l.setCv(cv));
            cv.setLangues(cvDTO.getLangues());
        }

        // Photo
        if (photo != null && !photo.isEmpty()) {
            cv.setPhoto(photo.getOriginalFilename());
            // ⚡ Optionnel : sauvegarder le fichier sur disque
        }

        CV savedCV = cvRepository.save(cv);
        return ResponseEntity.ok(savedCV);
    }

}
