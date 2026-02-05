package com.nightfury.policy_cloud_service.api;

import com.nightfury.policy_cloud_service.domain.Policy;
import com.nightfury.policy_cloud_service.dto.CreatePolicyRequest;
import com.nightfury.policy_cloud_service.application.PolicyService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.time.Duration;
import java.util.List;

@RestController
@RequestMapping("/policies")
@Slf4j
public class PolicyController {

    private final PolicyService service;

    public PolicyController(PolicyService service) {
        this.service = service;
    }

    @PostMapping
    public Mono<Policy> create(@Valid @RequestBody CreatePolicyRequest req) {
        log.info("creating policy via api {}", req.policyNumber());
        return service
                .createPolicy(req.policyNumber(), req.holderName());
    }

    @GetMapping
    public Flux<Policy> findAll() {
        log.info("fetching all policies via api");
        return service.getAllPolicies();
    }

}
