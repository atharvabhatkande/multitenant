package com.example.multitenant.controller;

import com.example.multitenant.service.TenantService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tenant")
@RequiredArgsConstructor
public class TenantController {

    private final TenantService tenantService;

    @PostMapping("/register")
    public String register(@RequestParam String tenantId) {

        tenantService.createTenant(tenantId);

        return "Tenant Created Successfully";
    }
}