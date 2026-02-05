package com.nightfury.policy_cloud_service.domain;

import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import java.time.Instant;
import java.util.UUID;

@Table(name = "policy")
@Getter
public class Policy {

    @Id
    private UUID id;

    private String policyNumber;
    private String holderName;
    private String status;
    private Instant createdAt;

    protected Policy() {
        // required by Spring Data
    }

    public Policy(String policyNumber, String holderName) {
        this.id = UUID.randomUUID();   // app-generated UUID (recommended)
        this.policyNumber = policyNumber;
        this.holderName = holderName;
        this.status = "ACTIVE";
        this.createdAt = Instant.now();
    }
}
