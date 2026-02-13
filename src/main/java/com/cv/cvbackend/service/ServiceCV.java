package com.cv.cvbackend.service;

import com.cv.cvbackend.entity.CV;
import com.cv.cvbackend.repository.CVRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceCV {

    @Autowired
    private CVRepository cvRepository;

    public List<CV> getAllCVs() {
        return cvRepository.findAll();
    }

    public Optional<CV> getCVById(Long id) {
        return cvRepository.findById(id);
    }

    public CV saveCV(CV cv) {
        return cvRepository.save(cv);
    }

    public void deleteCV(Long id) {
        cvRepository.deleteById(id);
    }

    public List<CV> getCVsByUserId(Long userId) {
        return cvRepository.findByUserId(userId);
    }
}
