package com.example.multitenant.service;


import com.example.multitenant.entity.Tenant;
import com.example.multitenant.repository.TenantRepository;
import lombok.RequiredArgsConstructor;
import org.flywaydb.core.Flyway;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;

@Service
@RequiredArgsConstructor
public class TenantService {

    private final JdbcTemplate jdbcTemplate;
    private final DataSource dataSource;
    private final TenantRepository tenantRepository;

    public void createTenant(String tenantId) {

        String schemaName = "tenant_" + tenantId;

        validateSchemaName(schemaName);

        createSchema(schemaName);

        saveTenant(tenantId, schemaName);

        runFlywayMigration(schemaName);
    }

    private void createSchema(String schemaName) {

        jdbcTemplate.execute(
                "CREATE SCHEMA IF NOT EXISTS " + schemaName
        );
    }

    private void saveTenant(String tenantId, String schemaName) {

        Tenant tenant = new Tenant();

        tenant.setTenantId(tenantId);
        tenant.setSchemaName(schemaName);

        tenantRepository.save(tenant);
    }

    private void runFlywayMigration(String schemaName) {

        Flyway flyway = Flyway.configure()
                .dataSource(dataSource)
                .schemas(schemaName)
                .locations("classpath:db/migration/tenant")
                .load();

        flyway.migrate();
    }

    private void validateSchemaName(String schemaName) {

        if (!schemaName.matches("[a-zA-Z0-9_]+")) {
            throw new RuntimeException("Invalid schema name");
        }
    }
}