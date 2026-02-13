package com.cv.cvbackend.repository;

import com.cv.cvbackend.entity.Langue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LangueRepository extends JpaRepository<Langue, Long> {


    List<Langue> findByCvId(Long cvId);
}
