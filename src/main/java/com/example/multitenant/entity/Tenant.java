package com.example.multitenant.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "tenants", schema = "master")
@Getter
@Setter
public class Tenant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String tenantId;

    @Column(unique = true)
    private String schemaName;

    private LocalDateTime createdAt = LocalDateTime.now();
}