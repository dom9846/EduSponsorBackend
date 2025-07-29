package com.example.edusponsor.repository;

import com.example.edusponsor.entity.Sponsor;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface SponsorRepository extends MongoRepository<Sponsor, String> {
    List<Sponsor> findByApprovedFalse();
}
