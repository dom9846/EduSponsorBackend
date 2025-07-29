package com.example.edusponsor.service;

import com.example.edusponsor.entity.*;
import com.example.edusponsor.enums.UserRole;
import com.example.edusponsor.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final InstitutionRepository institutionRepo;
    private final SponsorRepository sponsorRepo;
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    public List<Institution> getPendingInstitutions() {
        return institutionRepo.findByApprovedFalse();
    }

    public List<Sponsor> getPendingSponsors() {
        return sponsorRepo.findByApprovedFalse();
    }

    public ResponseEntity<?> approveInstitution(String institutionId, String username, String password) {
        Institution institution = institutionRepo.findById(institutionId)
                .orElseThrow(() -> new RuntimeException("Institution not found"));

        institution.setApproved(true);
        institutionRepo.save(institution);

        User user = User.builder()
                .id(institutionId)
                .username(username)
                .password(passwordEncoder.encode(password))
                .role(UserRole.INSTITUTION)
                .build();

        userRepo.save(user);
        return ResponseEntity.ok("Institution approved and user created");
    }

    public ResponseEntity<?> approveSponsor(String sponsorId, String username, String password) {
        Sponsor sponsor = sponsorRepo.findById(sponsorId)
                .orElseThrow(() -> new RuntimeException("Sponsor not found"));

        sponsor.setApproved(true);
        sponsorRepo.save(sponsor);

        User user = User.builder()
                .id(sponsorId)
                .username(username)
                .password(passwordEncoder.encode(password))
                .role(UserRole.SPONSOR)
                .build();

        userRepo.save(user);
        return ResponseEntity.ok("Sponsor approved and user created");
    }

    public ResponseEntity<?> rejectInstitution(String institutionId) {
        institutionRepo.deleteById(institutionId);
        return ResponseEntity.ok("Institution rejected and removed");
    }

    public ResponseEntity<?> rejectSponsor(String sponsorId) {
        sponsorRepo.deleteById(sponsorId);
        return ResponseEntity.ok("Sponsor rejected and removed");
    }
}
