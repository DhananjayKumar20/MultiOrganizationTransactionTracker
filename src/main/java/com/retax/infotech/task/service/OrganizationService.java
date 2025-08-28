package com.retax.infotech.task.service;

import com.retax.infotech.task.entity.Organization;
import com.retax.infotech.task.entity.User;
import com.retax.infotech.task.repository.OrganizationRepository;
import com.retax.infotech.task.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrganizationService {

    private final OrganizationRepository orgRepo;
    private final UserRepository userRepo;

    public OrganizationService(OrganizationRepository orgRepo, UserRepository userRepo) {
        this.orgRepo = orgRepo;
        this.userRepo = userRepo;
    }

    private String extractEmail(Authentication authentication) {
        Object principal = authentication.getPrincipal();
        if (principal instanceof org.springframework.security.core.userdetails.User userDetails) {
            return userDetails.getUsername(); // email from UserDetails
        } else if (principal instanceof String) {
            return (String) principal; // plain String
        }
        throw new RuntimeException("Unknown principal type: " + principal);
    }

    // Create Organization
    public Organization createOrganization(Authentication authentication, Organization org) {
        String email = extractEmail(authentication);
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));

        org.setOwner(user);
        return orgRepo.save(org);
    }

    // Fetch organizations of logged-in user
    public List<Organization> getMyOrganizations(Authentication authentication) {
        String email = extractEmail(authentication);
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));

        return orgRepo.findByOwnerId(user.getId());
    }
}
