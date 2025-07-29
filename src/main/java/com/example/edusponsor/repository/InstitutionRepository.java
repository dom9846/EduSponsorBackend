package com.example.edusponsor.repository;

import com.example.edusponsor.entity.Institution;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface InstitutionRepository extends MongoRepository<Institution, String> {
    List<Institution> findByApprovedFalse();
}
