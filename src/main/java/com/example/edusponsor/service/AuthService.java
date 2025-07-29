package com.example.edusponsor.service;

import com.example.edusponsor.dto.*;
import com.example.edusponsor.entity.*;
import com.example.edusponsor.enums.UserRole;
import com.example.edusponsor.repository.*;
import com.example.edusponsor.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    private final InstitutionRepository institutionRepo;
    private final SponsorRepository sponsorRepo;
    private final UserRepository userRepo;

    public ResponseEntity<?> registerInstitution(RegisterRequest req) {
        Institution institution = Institution.builder()
                .name(req.getName())
                .email(req.getEmail())
                .contact(req.getContact())
                .approved(false)
                .build();

        institution = institutionRepo.save(institution);
        return ResponseEntity.ok("Institution registered. Awaiting admin approval. ID: " + institution.getId());
    }

    public ResponseEntity<?> registerSponsor(RegisterRequest req) {
        Sponsor sponsor = Sponsor.builder()
                .name(req.getName())
                .email(req.getEmail())
                .organization(req.getOrganization())
                .approved(false)
                .build();

        sponsor = sponsorRepo.save(sponsor);
        return ResponseEntity.ok("Sponsor registered. Awaiting admin approval. ID: " + sponsor.getId());
    }

    public ResponseEntity<?> authenticateUser(LoginRequest loginRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        User user = userRepo.findByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtService.generateToken(user.getUsername(), user.getRole().name());
        return ResponseEntity.ok(token);
    }
}
