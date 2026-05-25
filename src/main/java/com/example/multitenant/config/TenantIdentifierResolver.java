package com.example.multitenant.config;


import com.example.multitenant.context.TenantContext;
import org.hibernate.context.spi.CurrentTenantIdentifierResolver;
import org.springframework.stereotype.Component;

@Component
public class TenantIdentifierResolver implements CurrentTenantIdentifierResolver<String> {

    @Override
    public String resolveCurrentTenantIdentifier() {

        String tenant = TenantContext.getTenant();

        return tenant != null
                ? tenant
                : "public";
    }

    @Override
    public boolean validateExistingCurrentSessions() {
        return true;
    }
}