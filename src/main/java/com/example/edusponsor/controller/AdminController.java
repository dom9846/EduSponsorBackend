package com.example.edusponsor.controller;

import com.example.edusponsor.entity.*;
import com.example.edusponsor.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @PostMapping("/pending/institutions")
    public List<Institution> getPendingInstitutions() {
        return adminService.getPendingInstitutions();
    }

    @GetMapping("/pending/sponsors")
    public List<Sponsor> getPendingSponsors() {
        return adminService.getPendingSponsors();
    }

    @PostMapping("/approve/institution/{id}")
    public ResponseEntity<?> approveInstitution(
            @PathVariable String id,
            @RequestParam String username,
            @RequestParam String password) {
        return adminService.approveInstitution(id, username, password);
    }

    @PostMapping("/approve/sponsor/{id}")
    public ResponseEntity<?> approveSponsor(
            @PathVariable String id,
            @RequestParam String username,
            @RequestParam String password) {
        return adminService.approveSponsor(id, username, password);
    }

    @DeleteMapping("/reject/institution/{id}")
    public ResponseEntity<?> rejectInstitution(@PathVariable String id) {
        return adminService.rejectInstitution(id);
    }

    @DeleteMapping("/reject/sponsor/{id}")
    public ResponseEntity<?> rejectSponsor(@PathVariable String id) {
        return adminService.rejectSponsor(id);
    }
}
