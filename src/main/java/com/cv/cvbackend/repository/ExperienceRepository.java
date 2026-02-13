package com.cv.cvbackend.repository;

import com.cv.cvbackend.entity.Experience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExperienceRepository extends JpaRepository<Experience, Long> {


    List<Experience> findByCvId(Long cvId);
}
