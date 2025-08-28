package com.retax.infotech.task.controller;

import com.retax.infotech.task.entity.Organization;
import com.retax.infotech.task.service.OrganizationService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/organizations")
public class OrganizationController {

    private final OrganizationService orgService;

    public OrganizationController(OrganizationService orgService) {
        this.orgService = orgService;
    }

    @PostMapping
    public Organization createOrganization(Authentication authentication, @RequestBody Organization org) {
        return orgService.createOrganization(authentication, org);
    }

    @GetMapping
    public List<Organization> getMyOrganizations(Authentication authentication) {
        return orgService.getMyOrganizations(authentication);
    }
}
