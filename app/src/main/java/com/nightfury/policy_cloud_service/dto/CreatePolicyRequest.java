package com.nightfury.policy_cloud_service.dto;

import jakarta.validation.constraints.NotBlank;

public record CreatePolicyRequest(
        @NotBlank String policyNumber,
        @NotBlank String holderName
) {}

